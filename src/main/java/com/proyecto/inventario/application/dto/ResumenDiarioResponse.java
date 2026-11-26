package com.proyecto.inventario.application.dto;

import java.time.LocalDate;
import java.util.List;

public record ResumenDiarioResponse(
    LocalDate fecha,
    Long ambienteId,
    String ambienteNombre,
    int totalBienes,
    int verificacionesRealizadas,
    boolean franjaMananaRegistrada,
    boolean franjaTardeRegistrada,
    boolean franjaNocheRegistrada,
    int totalNovedadesDelDia,
    List<VerificacionResponse> verificaciones
) {}
