package com.proyecto.inventario.application.dto;

import java.time.OffsetDateTime;

public record AmbienteResponse(
    Long id,
    String codigoCuentadante,
    String nombre,
    String regionalCodigo,
    String centroCodigo,
    String centroNombre,
    Boolean activo,
    int totalBienes,
    OffsetDateTime creadoEn
) {}
