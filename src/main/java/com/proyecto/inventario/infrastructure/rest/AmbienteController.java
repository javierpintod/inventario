package com.proyecto.inventario.infrastructure.rest;

import com.proyecto.inventario.application.dto.AmbienteResponse;
import com.proyecto.inventario.application.dto.BienResponse;
import com.proyecto.inventario.application.service.AmbienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ambientes")
public class AmbienteController {

    private final AmbienteService ambienteService;

    public AmbienteController(AmbienteService ambienteService) {
        this.ambienteService = ambienteService;
    }

    @GetMapping
    public ResponseEntity<List<AmbienteResponse>> listarAmbientes() {
        return ResponseEntity.ok(ambienteService.listarAmbientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AmbienteResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ambienteService.obtenerPorId(id));
    }

    @GetMapping("/{id}/bienes")
    public ResponseEntity<List<BienResponse>> listarBienesPorAmbiente(@PathVariable Long id) {
        return ResponseEntity.ok(ambienteService.listarBienesPorAmbiente(id));
    }
}
