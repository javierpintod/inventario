package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.EstadoBien;
import java.math.BigDecimal;

public record BienResponse(
    Long id,
    String placaSena,
    String descripcion,
    String modulo,
    String bodega,
    BigDecimal valorIngreso,
    EstadoBien estadoFisicoActual
) {}
