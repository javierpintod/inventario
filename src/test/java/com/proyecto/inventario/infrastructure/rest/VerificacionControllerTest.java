package com.proyecto.inventario.infrastructure.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.proyecto.inventario.application.dto.*;
import com.proyecto.inventario.application.service.ConsultaReportesService;
import com.proyecto.inventario.application.service.VerificacionService;
import com.proyecto.inventario.domain.model.EstadoBien;
import com.proyecto.inventario.domain.model.FranjaVerificacion;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VerificacionController.class)
class VerificacionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private VerificacionService verificacionService;

    @MockBean
    private ConsultaReportesService consultaReportesService;

    @Test
    @DisplayName("POST /api/v1/verificaciones debe registrar y retornar HTTP 201 Created")
    void debeRegistrarVerificacionExitosamente() throws Exception {
        RegistrarVerificacionRequest request = new RegistrarVerificacionRequest(
                1L,
                1L,
                LocalDate.of(2026, 11, 26),
                FranjaVerificacion.MANANA,
                "Sin novedades",
                "FirmaCarlos",
                List.of(new DetalleItemRequest(10L, "10104118894", EstadoBien.BUENO, false, null))
        );

        VerificacionResponse response = new VerificacionResponse(
                100L,
                1L,
                "AMBIENTE NTIC",
                "419527100000197",
                1L,
                "Carlos Pérez",
                LocalDate.of(2026, 11, 26),
                FranjaVerificacion.MANANA,
                OffsetDateTime.now(),
                OffsetDateTime.now(),
                1,
                1,
                0,
                "Sin novedades",
                "FirmaCarlos",
                List.of()
        );

        when(verificacionService.registrarVerificacion(any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/verificaciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100L))
                .andExpect(jsonPath("$.franja").value("MANANA"))
                .andExpect(jsonPath("$.ambienteNombre").value("AMBIENTE NTIC"))
                .andExpect(jsonPath("$.bienesConformes").value(1));
    }

    @Test
    @DisplayName("POST /api/v1/verificaciones con datos invalidos debe retornar ProblemDetail RFC 7807 (400 Bad Request)")
    void debeRetornarProblemDetailCuandoValidacionFalla() throws Exception {
        // Objeto sin franja ni items obligatorios
        RegistrarVerificacionRequest requestInvalido = new RegistrarVerificacionRequest(
                null,
                null,
                null,
                null,
                null,
                null,
                List.of()
        );

        mockMvc.perform(post("/api/v1/verificaciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(header().string("Content-Type", "application/problem+json"))
                .andExpect(jsonPath("$.title").value("Error de Validación de Entrada"))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.type").value("https://inventario.sena.edu.co/errores/validacion"));
    }

    @Test
    @DisplayName("GET /api/v1/verificaciones/diario debe retornar el resumen de las tres franjas")
    void debeRetornarResumenDiario() throws Exception {
        ResumenDiarioResponse resumen = new ResumenDiarioResponse(
                LocalDate.of(2026, 11, 26),
                1L,
                "AMBIENTE NTIC",
                382,
                3,
                true,
                true,
                true,
                2,
                List.of()
        );

        when(consultaReportesService.obtenerResumenDiario(any(), any())).thenReturn(resumen);

        mockMvc.perform(get("/api/v1/verificaciones/diario")
                        .param("ambienteId", "1")
                        .param("fecha", "2026-11-26"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.verificacionesRealizadas").value(3))
                .andExpect(jsonPath("$.franjaMananaRegistrada").value(true))
                .andExpect(jsonPath("$.franjaTardeRegistrada").value(true))
                .andExpect(jsonPath("$.franjaNocheRegistrada").value(true))
                .andExpect(jsonPath("$.totalNovedadesDelDia").value(2));
    }
}
