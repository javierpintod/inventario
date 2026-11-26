package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.EstadoBien;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DetalleItemRequest(
    @NotNull(message = "El id del bien es obligatorio")
    Long bienId,

    @NotBlank(message = "La placa SENA es requerida")
    String placaSena,

    @NotNull(message = "El estado constatado es obligatorio")
    EstadoBien estadoConstatado,

    boolean tieneNovedad,

    @Valid
    RegistrarNovedadRequest novedad
) {}
