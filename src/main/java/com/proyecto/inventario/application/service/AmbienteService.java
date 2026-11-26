package com.proyecto.inventario.application.service;

import com.proyecto.inventario.application.dto.AmbienteResponse;
import com.proyecto.inventario.application.dto.BienResponse;
import com.proyecto.inventario.domain.model.Ambiente;
import com.proyecto.inventario.domain.model.Bien;
import com.proyecto.inventario.domain.repository.AmbienteRepository;
import com.proyecto.inventario.domain.repository.BienRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class AmbienteService {

    private final AmbienteRepository ambienteRepository;
    private final BienRepository bienRepository;

    public AmbienteService(AmbienteRepository ambienteRepository, BienRepository bienRepository) {
        this.ambienteRepository = ambienteRepository;
        this.bienRepository = bienRepository;
    }

    public List<AmbienteResponse> listarAmbientes() {
        return ambienteRepository.findAll().stream()
                .map(this::mapearAmbiente)
                .toList();
    }

    public AmbienteResponse obtenerPorId(Long id) {
        return ambienteRepository.findById(id)
                .map(this::mapearAmbiente)
                .orElseThrow(() -> new NoSuchElementException("Ambiente con ID " + id + " no encontrado"));
    }

    public List<BienResponse> listarBienesPorAmbiente(Long ambienteId) {
        if (!ambienteRepository.existsById(ambienteId)) {
            throw new NoSuchElementException("Ambiente con ID " + ambienteId + " no encontrado");
        }
        return bienRepository.findByAmbienteId(ambienteId).stream()
                .map(this::mapearBien)
                .toList();
    }

    private AmbienteResponse mapearAmbiente(Ambiente a) {
        int total = (int) bienRepository.countByAmbienteId(a.getId());
        return new AmbienteResponse(
                a.getId(),
                a.getCodigoCuentadante(),
                a.getNombre(),
                a.getRegionalCodigo(),
                a.getCentroCodigo(),
                a.getCentroNombre(),
                a.getActivo(),
                total,
                a.getCreadoEn()
        );
    }

    private BienResponse mapearBien(Bien b) {
        return new BienResponse(
                b.getId(),
                b.getPlacaSena(),
                b.getDescripcion(),
                b.getModulo(),
                b.getBodega(),
                b.getValorIngreso(),
                b.getEstadoFisicoActual()
        );
    }
}
