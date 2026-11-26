package com.proyecto.inventario.domain.repository;

import com.proyecto.inventario.domain.model.Ambiente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AmbienteRepository extends JpaRepository<Ambiente, Long> {

    @Query("SELECT a FROM Ambiente a WHERE a.codigoCuentadante = :codigoCuentadante AND a.activo = true")
    Optional<Ambiente> findByCodigoCuentadante(@Param("codigoCuentadante") String codigoCuentadante);

    @Query("SELECT a FROM Ambiente a LEFT JOIN FETCH a.bienes WHERE a.id = :id")
    Optional<Ambiente> findByIdConBienes(@Param("id") Long id);
}
