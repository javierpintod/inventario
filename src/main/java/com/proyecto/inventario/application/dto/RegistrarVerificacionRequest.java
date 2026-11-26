package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.FranjaVerificacion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public record RegistrarVerificacionRequest(
    @NotNull(message = "El id del ambiente es obligatorio")
    Long ambienteId,

    @NotNull(message = "El id del instructor es obligatorio")
    Long instructorId,

    LocalDate fecha,

    @NotNull(message = "La franja (MANANA, TARDE, NOCHE) es obligatoria")
    FranjaVerificacion franja,

    String observacionesGenerales,

    String firmaDigitalInstructor,

    @NotEmpty(message = "Debe incluir el detalle de elementos verificados")
    @Valid
    List<DetalleItemRequest> items
) {}
