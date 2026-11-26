package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "instructores")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "documento_identidad", unique = true, nullable = false, length = 20)
    private String documentoIdentidad;

    @Column(name = "nombre_completo", nullable = false, length = 120)
    private String nombreCompleto;

    @Column(name = "correo_institucional", unique = true, nullable = false, length = 100)
    private String correoInstitucional;

    @Column(nullable = false)
    private Boolean activo = true;

    protected Instructor() {}

    public Instructor(String documentoIdentidad, String nombreCompleto, String correoInstitucional) {
        this(null, documentoIdentidad, nombreCompleto, correoInstitucional);
    }

    public Instructor(Long id, String documentoIdentidad, String nombreCompleto, String correoInstitucional) {
        this.id = id;
        this.documentoIdentidad = documentoIdentidad;
        this.nombreCompleto = nombreCompleto;
        this.correoInstitucional = correoInstitucional;
        this.activo = true;
    }

    public Long getId() { return id; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreoInstitucional() { return correoInstitucional; }
    public Boolean getActivo() { return activo; }
}
