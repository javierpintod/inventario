package com.proyecto.inventario.domain.repository;

import com.proyecto.inventario.domain.model.FranjaVerificacion;
import com.proyecto.inventario.domain.model.Verificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VerificacionRepository extends JpaRepository<Verificacion, Long> {

    @Query("SELECT v FROM Verificacion v WHERE v.ambiente.id = :ambienteId AND v.fecha = :fecha AND v.franja = :franja")
    Optional<Verificacion> findByAmbienteAndFechaAndFranja(
            @Param("ambienteId") Long ambienteId,
            @Param("fecha") LocalDate fecha,
            @Param("franja") FranjaVerificacion franja
    );

    @Query("SELECT v FROM Verificacion v WHERE v.fecha = :fecha AND v.ambiente.id = :ambienteId ORDER BY v.horaInicio ASC")
    List<Verificacion> findByFechaAndAmbiente(
            @Param("fecha") LocalDate fecha,
            @Param("ambienteId") Long ambienteId
    );

    @Query("SELECT v FROM Verificacion v WHERE v.fecha = :fecha ORDER BY v.horaInicio ASC")
    List<Verificacion> findByFecha(@Param("fecha") LocalDate fecha);
}
