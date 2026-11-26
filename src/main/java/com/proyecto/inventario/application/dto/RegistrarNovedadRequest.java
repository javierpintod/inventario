package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.SeveridadNovedad;
import com.proyecto.inventario.domain.model.TipoNovedad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistrarNovedadRequest(
    @NotNull(message = "El tipo de novedad es obligatorio")
    TipoNovedad tipoNovedad,

    @NotBlank(message = "La descripción de la novedad no puede estar vacía")
    String descripcion,

    SeveridadNovedad severidad
) {}
