package com.proyecto.inventario.application.dto;

import com.proyecto.inventario.domain.model.EstadoNovedad;
import com.proyecto.inventario.domain.model.SeveridadNovedad;
import com.proyecto.inventario.domain.model.TipoNovedad;
import java.time.OffsetDateTime;

public record NovedadResponse(
    Long id,
    String placaSena,
    String descripcionBien,
    TipoNovedad tipoNovedad,
    String descripcion,
    SeveridadNovedad severidad,
    EstadoNovedad estadoSolucion,
    OffsetDateTime creadoEn
) {}
