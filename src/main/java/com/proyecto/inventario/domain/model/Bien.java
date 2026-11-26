package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "bienes")
public class Bien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ambiente_id", nullable = false)
    private Ambiente ambiente;

    @Column(name = "placa_sena", unique = true, nullable = false, length = 30)
    private String placaSena;

    @Column(nullable = false, length = 200)
    private String descripcion;

    @Column(nullable = false, length = 20)
    private String modulo = "INVE";

    @Column(nullable = false, length = 100)
    private String bodega;

    @Column(name = "valor_ingreso", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorIngreso;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_fisico_actual", nullable = false, length = 20)
    private EstadoBien estadoFisicoActual = EstadoBien.BUENO;

    @Column(name = "creado_en", updatable = false)
    private OffsetDateTime creadoEn = OffsetDateTime.now();

    protected Bien() {}

    public Bien(Ambiente ambiente, String placaSena, String descripcion, String modulo, String bodega, BigDecimal valorIngreso, EstadoBien estadoFisicoActual) {
        this(null, ambiente, placaSena, descripcion, modulo, bodega, valorIngreso, estadoFisicoActual);
    }

    public Bien(Long id, Ambiente ambiente, String placaSena, String descripcion, String modulo, String bodega, BigDecimal valorIngreso, EstadoBien estadoFisicoActual) {
        this.id = id;
        this.ambiente = ambiente;
        this.placaSena = placaSena;
        this.descripcion = descripcion;
        this.modulo = modulo;
        this.bodega = bodega;
        this.valorIngreso = valorIngreso;
        this.estadoFisicoActual = estadoFisicoActual != null ? estadoFisicoActual : EstadoBien.BUENO;
        this.creadoEn = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public Ambiente getAmbiente() { return ambiente; }
    public String getPlacaSena() { return placaSena; }
    public String getDescripcion() { return descripcion; }
    public String getModulo() { return modulo; }
    public String getBodega() { return bodega; }
    public BigDecimal getValorIngreso() { return valorIngreso; }
    public EstadoBien getEstadoFisicoActual() { return estadoFisicoActual; }
    public void setEstadoFisicoActual(EstadoBien estadoFisicoActual) { this.estadoFisicoActual = estadoFisicoActual; }
    public OffsetDateTime getCreadoEn() { return creadoEn; }
}
