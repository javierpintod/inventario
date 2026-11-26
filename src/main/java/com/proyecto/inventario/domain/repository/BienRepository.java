package com.proyecto.inventario.domain.repository;

import com.proyecto.inventario.domain.model.Bien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BienRepository extends JpaRepository<Bien, Long> {

    @Query("SELECT b FROM Bien b WHERE b.ambiente.id = :ambienteId ORDER BY b.id ASC")
    List<Bien> findByAmbienteId(@Param("ambienteId") Long ambienteId);

    @Query("SELECT b FROM Bien b WHERE b.placaSena = :placaSena")
    Optional<Bien> findByPlacaSena(@Param("placaSena") String placaSena);

    @Query("SELECT COUNT(b) FROM Bien b WHERE b.ambiente.id = :ambienteId")
    long countByAmbienteId(@Param("ambienteId") Long ambienteId);
}
