package com.proyecto.inventario.application.service;

import com.proyecto.inventario.application.dto.*;
import com.proyecto.inventario.domain.model.*;
import com.proyecto.inventario.domain.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class VerificacionService {

    private final VerificacionRepository verificacionRepository;
    private final AmbienteRepository ambienteRepository;
    private final InstructorRepository instructorRepository;
    private final BienRepository bienRepository;

    public VerificacionService(VerificacionRepository verificacionRepository,
                               AmbienteRepository ambienteRepository,
                               InstructorRepository instructorRepository,
                               BienRepository bienRepository) {
        this.verificacionRepository = verificacionRepository;
        this.ambienteRepository = ambienteRepository;
        this.instructorRepository = instructorRepository;
        this.bienRepository = bienRepository;
    }

    public VerificacionResponse registrarVerificacion(RegistrarVerificacionRequest request) {
        Ambiente ambiente = ambienteRepository.findById(request.ambienteId())
                .orElseThrow(() -> new NoSuchElementException("Ambiente con ID " + request.ambienteId() + " no encontrado"));

        Instructor instructor = instructorRepository.findById(request.instructorId())
                .orElseThrow(() -> new NoSuchElementException("Instructor con ID " + request.instructorId() + " no encontrado"));

        LocalDate fecha = request.fecha() != null ? request.fecha() : LocalDate.now();

        // Validar unicidad de verificación por fecha y franja para el ambiente
        if (verificacionRepository.findByAmbienteAndFechaAndFranja(ambiente.getId(), fecha, request.franja()).isPresent()) {
            throw new IllegalStateException("El ambiente '" + ambiente.getNombre() + "' ya tiene una verificación registrada para la fecha " + fecha + " en la franja " + request.franja());
        }

        List<Bien> bienesDelAmbiente = bienRepository.findByAmbienteId(ambiente.getId());
        int totalBienes = bienesDelAmbiente.size();

        Verificacion verificacion = new Verificacion(
                ambiente,
                instructor,
                fecha,
                request.franja(),
                totalBienes,
                request.observacionesGenerales(),
                request.firmaDigitalInstructor()
        );

        for (DetalleItemRequest itemReq : request.items()) {
            Bien bien = bienRepository.findById(itemReq.bienId())
                    .orElseThrow(() -> new NoSuchElementException("Bien con ID " + itemReq.bienId() + " no encontrado"));

            if (!bien.getAmbiente().getId().equals(ambiente.getId())) {
                throw new IllegalArgumentException("El bien con placa SENA " + bien.getPlacaSena() + " no pertenece al ambiente " + ambiente.getNombre());
            }

            DetalleVerificacion detalle = new DetalleVerificacion(
                    verificacion,
                    bien,
                    itemReq.estadoConstatado(),
                    itemReq.tieneNovedad()
            );

            if (itemReq.tieneNovedad() && itemReq.novedad() != null) {
                RegistrarNovedadRequest novReq = itemReq.novedad();
                Novedad novedad = new Novedad(
                        detalle,
                        novReq.tipoNovedad(),
                        novReq.descripcion(),
                        novReq.severidad()
                );
                detalle.setNovedad(novedad);

                // Actualizar estado físico actual del bien si cambió
                if (itemReq.estadoConstatado() != null && itemReq.estadoConstatado() != bien.getEstadoFisicoActual()) {
                    bien.setEstadoFisicoActual(itemReq.estadoConstatado());
                    bienRepository.save(bien);
                }
            }

            verificacion.agregarDetalle(detalle);
        }

        verificacion.setHoraFin(OffsetDateTime.now());
        Verificacion guardada = verificacionRepository.save(verificacion);

        return mapearVerificacionResponse(guardada);
    }

    public VerificacionResponse mapearVerificacionResponse(Verificacion v) {
        List<DetalleVerificacionResponse> detallesResponse = v.getDetalles().stream().map(d -> {
            NovedadResponse novResp = null;
            if (d.getNovedad() != null) {
                Novedad n = d.getNovedad();
                novResp = new NovedadResponse(
                        n.getId(),
                        d.getBien().getPlacaSena(),
                        d.getBien().getDescripcion(),
                        n.getTipoNovedad(),
                        n.getDescripcion(),
                        n.getSeveridad(),
                        n.getEstadoSolucion(),
                        n.getCreadoEn()
                );
            }
            return new DetalleVerificacionResponse(
                    d.getId(),
                    d.getBien().getId(),
                    d.getBien().getPlacaSena(),
                    d.getBien().getDescripcion(),
                    d.getEstadoConstatado(),
                    d.getTieneNovedad(),
                    novResp
            );
        }).toList();

        return new VerificacionResponse(
                v.getId(),
                v.getAmbiente().getId(),
                v.getAmbiente().getNombre(),
                v.getAmbiente().getCodigoCuentadante(),
                v.getInstructor().getId(),
                v.getInstructor().getNombreCompleto(),
                v.getFecha(),
                v.getFranja(),
                v.getHoraInicio(),
                v.getHoraFin(),
                v.getTotalBienesAmbiente(),
                v.getBienesConformes(),
                v.getBienesConNovedad(),
                v.getObservacionesGenerales(),
                v.getFirmaDigitalInstructor(),
                detallesResponse
        );
    }
}
