package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ambientes")
public class Ambiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_cuentadante", unique = true, nullable = false, length = 50)
    private String codigoCuentadante;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(name = "regional_codigo", nullable = false, length = 10)
    private String regionalCodigo;

    @Column(name = "centro_codigo", nullable = false, length = 20)
    private String centroCodigo;

    @Column(name = "centro_nombre", nullable = false, length = 150)
    private String centroNombre;

    @Column(nullable = false)
    private Boolean activo = true;

    @Column(name = "creado_en", updatable = false)
    private OffsetDateTime creadoEn = OffsetDateTime.now();

    @OneToMany(mappedBy = "ambiente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bien> bienes = new ArrayList<>();

    protected Ambiente() {}

    public Ambiente(String codigoCuentadante, String nombre, String regionalCodigo, String centroCodigo, String centroNombre) {
        this(null, codigoCuentadante, nombre, regionalCodigo, centroCodigo, centroNombre);
    }

    public Ambiente(Long id, String codigoCuentadante, String nombre, String regionalCodigo, String centroCodigo, String centroNombre) {
        this.id = id;
        this.codigoCuentadante = codigoCuentadante;
        this.nombre = nombre;
        this.regionalCodigo = regionalCodigo;
        this.centroCodigo = centroCodigo;
        this.centroNombre = centroNombre;
        this.activo = true;
        this.creadoEn = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public String getCodigoCuentadante() { return codigoCuentadante; }
    public String getNombre() { return nombre; }
    public String getRegionalCodigo() { return regionalCodigo; }
    public String getCentroCodigo() { return centroCodigo; }
    public String getCentroNombre() { return centroNombre; }
    public Boolean getActivo() { return activo; }
    public OffsetDateTime getCreadoEn() { return creadoEn; }
    public List<Bien> getBienes() { return bienes; }
}
