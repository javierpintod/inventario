package com.proyecto.inventario.application.dto;

public record InstructorResponse(
    Long id,
    String documentoIdentidad,
    String nombreCompleto,
    String correoInstitucional,
    Boolean activo
) {}
