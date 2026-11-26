package com.proyecto.inventario.domain.repository;

import com.proyecto.inventario.domain.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    @Query("SELECT i FROM Instructor i WHERE i.documentoIdentidad = :documento AND i.activo = true")
    Optional<Instructor> findByDocumentoIdentidad(@Param("documento") String documento);
}
