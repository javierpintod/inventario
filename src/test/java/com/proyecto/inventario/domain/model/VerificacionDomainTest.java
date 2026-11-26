package com.proyecto.inventario.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VerificacionDomainTest {

    @Test
    @DisplayName("Debe recalcular conformes y novedades al agregar detalles a la verificación")
    void debeRecalcularTotalesAlAgregarDetalles() {
        Ambiente ambiente = new Ambiente("419527100000197", "AMBIENTE NTIC", "41", "952710", "CENTRO HUILA");
        Instructor instructor = new Instructor("1075234567", "Carlos Pérez", "cperez@sena.edu.co");
        Bien bien1 = new Bien(ambiente, "10104118894", "CPU INTEGRADA", "INVE", "BODEGA 1", BigDecimal.valueOf(3373931.00), EstadoBien.BUENO);
        Bien bien2 = new Bien(ambiente, "95271024563", "MONITOR", "INVE", "BODEGA 1", BigDecimal.valueOf(1108575.00), EstadoBien.BUENO);

        Verificacion verificacion = new Verificacion(ambiente, instructor, LocalDate.now(), FranjaVerificacion.MANANA, 2, "Sin novedad general", "FirmaCarlos");

        DetalleVerificacion detalle1 = new DetalleVerificacion(verificacion, bien1, EstadoBien.BUENO, false);
        DetalleVerificacion detalle2 = new DetalleVerificacion(verificacion, bien2, EstadoBien.MALO, true);
        Novedad novedad = new Novedad(detalle2, TipoNovedad.FALLA_FUNCIONAL, "Pantalla rota", SeveridadNovedad.ALTA);
        detalle2.setNovedad(novedad);

        verificacion.agregarDetalle(detalle1);
        verificacion.agregarDetalle(detalle2);

        assertEquals(2, verificacion.getDetalles().size());
        assertEquals(1, verificacion.getBienesConformes());
        assertEquals(1, verificacion.getBienesConNovedad());
        assertEquals("FirmaCarlos", verificacion.getFirmaDigitalInstructor());
        assertEquals(FranjaVerificacion.MANANA, verificacion.getFranja());
    }
}
