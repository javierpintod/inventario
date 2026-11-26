package com.proyecto.inventario.application.service;

import com.proyecto.inventario.application.dto.*;
import com.proyecto.inventario.domain.model.*;
import com.proyecto.inventario.domain.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VerificacionServiceTest {

    @Mock
    private VerificacionRepository verificacionRepository;

    @Mock
    private AmbienteRepository ambienteRepository;

    @Mock
    private InstructorRepository instructorRepository;

    @Mock
    private BienRepository bienRepository;

    @InjectMocks
    private VerificacionService verificacionService;

    private Ambiente ambiente;
    private Instructor instructor;
    private Bien bien1;
    private Bien bien2;

    @BeforeEach
    void setUp() {
        ambiente = new Ambiente(1L, "419527100000197", "AMBIENTE NTIC", "41", "952710", "CENTRO HUILA");
        instructor = new Instructor(1L, "1075234567", "Carlos Pérez", "cperez@sena.edu.co");
        bien1 = new Bien(10L, ambiente, "10104118894", "CPU INTEGRADA", "INVE", "CENTRO HUILA", BigDecimal.valueOf(3373931.00), EstadoBien.BUENO);
        bien2 = new Bien(20L, ambiente, "95271024565", "MOUSE", "INVE", "CENTRO HUILA", BigDecimal.valueOf(147810.00), EstadoBien.BUENO);
    }

    @Test
    @DisplayName("Debe registrar exitosamente una verificación con novedad y actualizar estado del bien")
    void debeRegistrarVerificacionConNovedadExitosamente() {
        when(ambienteRepository.findById(1L)).thenReturn(Optional.of(ambiente));
        when(instructorRepository.findById(1L)).thenReturn(Optional.of(instructor));
        when(verificacionRepository.findByAmbienteAndFechaAndFranja(any(), any(), any())).thenReturn(Optional.empty());
        when(bienRepository.findByAmbienteId(any())).thenReturn(List.of(bien1, bien2));
        when(bienRepository.findById(10L)).thenReturn(Optional.of(bien1));
        when(bienRepository.findById(20L)).thenReturn(Optional.of(bien2));
        when(verificacionRepository.save(any(Verificacion.class))).thenAnswer(invocation -> invocation.getArgument(0));

        RegistrarNovedadRequest novedadReq = new RegistrarNovedadRequest(TipoNovedad.DANO_FISICO, "Cable USB trozado", SeveridadNovedad.MEDIA);
        DetalleItemRequest item1 = new DetalleItemRequest(10L, "10104118894", EstadoBien.BUENO, false, null);
        DetalleItemRequest item2 = new DetalleItemRequest(20L, "95271024565", EstadoBien.MALO, true, novedadReq);

        RegistrarVerificacionRequest request = new RegistrarVerificacionRequest(
                1L,
                1L,
                LocalDate.of(2026, 11, 26),
                FranjaVerificacion.TARDE,
                "Se reporta daño en mouse",
                "FirmaDigitalCarlos",
                List.of(item1, item2)
        );

        VerificacionResponse response = verificacionService.registrarVerificacion(request);

        assertNotNull(response);
        assertEquals(FranjaVerificacion.TARDE, response.franja());
        assertEquals(2, response.totalBienesAmbiente());
        assertEquals(1, response.bienesConformes());
        assertEquals(1, response.bienesConNovedad());
        assertEquals(EstadoBien.MALO, bien2.getEstadoFisicoActual());
        verify(bienRepository, times(1)).save(bien2);
        verify(verificacionRepository, times(1)).save(any(Verificacion.class));
    }

    @Test
    @DisplayName("Debe lanzar IllegalStateException si la franja ya fue registrada en la misma fecha")
    void debeLanzarExcepcionSiFranjaYaRegistrada() {
        when(ambienteRepository.findById(1L)).thenReturn(Optional.of(ambiente));
        when(instructorRepository.findById(1L)).thenReturn(Optional.of(instructor));
        when(verificacionRepository.findByAmbienteAndFechaAndFranja(any(), any(), any()))
                .thenReturn(Optional.of(mock(Verificacion.class)));

        RegistrarVerificacionRequest request = new RegistrarVerificacionRequest(
                1L,
                1L,
                LocalDate.of(2026, 11, 26),
                FranjaVerificacion.MANANA,
                null,
                null,
                List.of(new DetalleItemRequest(10L, "10104118894", EstadoBien.BUENO, false, null))
        );

        assertThrows(IllegalStateException.class, () -> verificacionService.registrarVerificacion(request));
        verify(verificacionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Debe lanzar NoSuchElementException si el ambiente no existe")
    void debeLanzarExcepcionSiAmbienteNoExiste() {
        when(ambienteRepository.findById(99L)).thenReturn(Optional.empty());

        RegistrarVerificacionRequest request = new RegistrarVerificacionRequest(
                99L,
                1L,
                LocalDate.now(),
                FranjaVerificacion.MANANA,
                null,
                null,
                List.of()
        );

        assertThrows(NoSuchElementException.class, () -> verificacionService.registrarVerificacion(request));
    }
}
