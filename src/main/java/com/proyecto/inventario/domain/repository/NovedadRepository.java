package com.proyecto.inventario.domain.repository;

import com.proyecto.inventario.domain.model.EstadoNovedad;
import com.proyecto.inventario.domain.model.Novedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NovedadRepository extends JpaRepository<Novedad, Long> {

    @Query("SELECT n FROM Novedad n WHERE n.estadoSolucion = :estado ORDER BY n.creadoEn DESC")
    List<Novedad> findByEstadoSolucion(@Param("estado") EstadoNovedad estado);
}
