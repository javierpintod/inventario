package com.proyecto.inventario.application.service;

import com.proyecto.inventario.application.dto.ResumenDiarioResponse;
import com.proyecto.inventario.application.dto.VerificacionResponse;
import com.proyecto.inventario.domain.model.Ambiente;
import com.proyecto.inventario.domain.model.FranjaVerificacion;
import com.proyecto.inventario.domain.model.Verificacion;
import com.proyecto.inventario.domain.repository.AmbienteRepository;
import com.proyecto.inventario.domain.repository.VerificacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class ConsultaReportesService {

    private final VerificacionRepository verificacionRepository;
    private final AmbienteRepository ambienteRepository;
    private final VerificacionService verificacionService;

    public ConsultaReportesService(VerificacionRepository verificacionRepository,
                                   AmbienteRepository ambienteRepository,
                                   VerificacionService verificacionService) {
        this.verificacionRepository = verificacionRepository;
        this.ambienteRepository = ambienteRepository;
        this.verificacionService = verificacionService;
    }

    public List<VerificacionResponse> consultarPorFechaYAmbiente(LocalDate fecha, Long ambienteId) {
        LocalDate f = fecha != null ? fecha : LocalDate.now();
        List<Verificacion> verificaciones;
        if (ambienteId != null) {
            verificaciones = verificacionRepository.findByFechaAndAmbiente(f, ambienteId);
        } else {
            verificaciones = verificacionRepository.findByFecha(f);
        }
        return verificaciones.stream()
                .map(verificacionService::mapearVerificacionResponse)
                .toList();
    }

    public ResumenDiarioResponse obtenerResumenDiario(Long ambienteId, LocalDate fecha) {
        Ambiente ambiente = ambienteRepository.findById(ambienteId)
                .orElseThrow(() -> new NoSuchElementException("Ambiente con ID " + ambienteId + " no encontrado"));

        LocalDate f = fecha != null ? fecha : LocalDate.now();
        List<Verificacion> lista = verificacionRepository.findByFechaAndAmbiente(f, ambienteId);

        boolean manana = lista.stream().anyMatch(v -> v.getFranja() == FranjaVerificacion.MANANA);
        boolean tarde = lista.stream().anyMatch(v -> v.getFranja() == FranjaVerificacion.TARDE);
        boolean noche = lista.stream().anyMatch(v -> v.getFranja() == FranjaVerificacion.NOCHE);

        int totalNovedades = lista.stream().mapToInt(Verificacion::getBienesConNovedad).sum();

        List<VerificacionResponse> respuestas = lista.stream()
                .map(verificacionService::mapearVerificacionResponse)
                .toList();

        return new ResumenDiarioResponse(
                f,
                ambiente.getId(),
                ambiente.getNombre(),
                ambiente.getBienes().size(),
                lista.size(),
                manana,
                tarde,
                noche,
                totalNovedades,
                respuestas
        );
    }
}
