package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.EstadoBien;

public record DetalleVerificacionResponse(
    Long id,
    Long bienId,
    String placaSena,
    String descripcionBien,
    EstadoBien estadoConstatado,
    boolean tieneNovedad,
    NovedadResponse novedad
) {}
