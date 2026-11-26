package com.proyecto.inventario.infrastructure.rest;

import com.proyecto.inventario.application.dto.RegistrarVerificacionRequest;
import com.proyecto.inventario.application.dto.ResumenDiarioResponse;
import com.proyecto.inventario.application.dto.VerificacionResponse;
import com.proyecto.inventario.application.service.ConsultaReportesService;
import com.proyecto.inventario.application.service.VerificacionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/verificaciones")
public class VerificacionController {

    private final VerificacionService verificacionService;
    private final ConsultaReportesService consultaReportesService;

    public VerificacionController(VerificacionService verificacionService,
                                  ConsultaReportesService consultaReportesService) {
        this.verificacionService = verificacionService;
        this.consultaReportesService = consultaReportesService;
    }

    @PostMapping
    public ResponseEntity<VerificacionResponse> registrarVerificacion(
            @Valid @RequestBody RegistrarVerificacionRequest request) {
        VerificacionResponse response = verificacionService.registrarVerificacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<VerificacionResponse>> consultarVerificaciones(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) Long ambienteId) {
        return ResponseEntity.ok(consultaReportesService.consultarPorFechaYAmbiente(fecha, ambienteId));
    }

    @GetMapping("/diario")
    public ResponseEntity<ResumenDiarioResponse> obtenerResumenDiario(
            @RequestParam Long ambienteId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(consultaReportesService.obtenerResumenDiario(ambienteId, fecha));
    }
}
