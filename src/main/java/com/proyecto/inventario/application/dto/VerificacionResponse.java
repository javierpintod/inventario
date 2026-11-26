package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.FranjaVerificacion;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public record VerificacionResponse(
    Long id,
    Long ambienteId,
    String ambienteNombre,
    String codigoCuentadante,
    Long instructorId,
    String instructorNombre,
    LocalDate fecha,
    FranjaVerificacion franja,
    OffsetDateTime horaInicio,
    OffsetDateTime horaFin,
    int totalBienesAmbiente,
    int bienesConformes,
    int bienesConNovedad,
    String observacionesGenerales,
    String firmaDigitalInstructor,
    List<DetalleVerificacionResponse> detalles
) {}
