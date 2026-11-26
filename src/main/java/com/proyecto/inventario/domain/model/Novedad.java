package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "novedades")
public class Novedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "detalle_verificacion_id", nullable = false, unique = true)
    private DetalleVerificacion detalleVerificacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_novedad", nullable = false, length = 30)
    private TipoNovedad tipoNovedad;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private SeveridadNovedad severidad = SeveridadNovedad.MEDIA;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_solucion", nullable = false, length = 20)
    private EstadoNovedad estadoSolucion = EstadoNovedad.ABIERTA;

    @Column(name = "creado_en", updatable = false)
    private OffsetDateTime creadoEn = OffsetDateTime.now();

    protected Novedad() {}

    public Novedad(DetalleVerificacion detalleVerificacion, TipoNovedad tipoNovedad, String descripcion, SeveridadNovedad severidad) {
        this.detalleVerificacion = detalleVerificacion;
        this.tipoNovedad = tipoNovedad;
        this.descripcion = descripcion;
        this.severidad = severidad != null ? severidad : SeveridadNovedad.MEDIA;
        this.estadoSolucion = EstadoNovedad.ABIERTA;
        this.creadoEn = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public DetalleVerificacion getDetalleVerificacion() { return detalleVerificacion; }
    public void setDetalleVerificacion(DetalleVerificacion detalleVerificacion) { this.detalleVerificacion = detalleVerificacion; }
    public TipoNovedad getTipoNovedad() { return tipoNovedad; }
    public String getDescripcion() { return descripcion; }
    public SeveridadNovedad getSeveridad() { return severidad; }
    public EstadoNovedad getEstadoSolucion() { return estadoSolucion; }
    public void setEstadoSolucion(EstadoNovedad estadoSolucion) { this.estadoSolucion = estadoSolucion; }
    public OffsetDateTime getCreadoEn() { return creadoEn; }
}
