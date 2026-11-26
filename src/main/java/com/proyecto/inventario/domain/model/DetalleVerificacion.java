package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_verificaciones", uniqueConstraints = {
    @UniqueConstraint(name = "uk_verificacion_bien", columnNames = {"verificacion_id", "bien_id"})
})
public class DetalleVerificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "verificacion_id", nullable = false)
    private Verificacion verificacion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bien_id", nullable = false)
    private Bien bien;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_constatado", nullable = false, length = 20)
    private EstadoBien estadoConstatado;

    @Column(name = "tiene_novedad", nullable = false)
    private Boolean tieneNovedad = false;

    @OneToOne(mappedBy = "detalleVerificacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private Novedad novedad;

    protected DetalleVerificacion() {}

    public DetalleVerificacion(Verificacion verificacion, Bien bien, EstadoBien estadoConstatado, Boolean tieneNovedad) {
        this.verificacion = verificacion;
        this.bien = bien;
        this.estadoConstatado = estadoConstatado != null ? estadoConstatado : EstadoBien.BUENO;
        this.tieneNovedad = tieneNovedad != null ? tieneNovedad : false;
    }

    public void setNovedad(Novedad novedad) {
        this.novedad = novedad;
        if (novedad != null) {
            novedad.setDetalleVerificacion(this);
            this.tieneNovedad = true;
        }
    }

    public Long getId() { return id; }
    public Verificacion getVerificacion() { return verificacion; }
    public void setVerificacion(Verificacion verificacion) { this.verificacion = verificacion; }
    public Bien getBien() { return bien; }
    public EstadoBien getEstadoConstatado() { return estadoConstatado; }
    public Boolean getTieneNovedad() { return tieneNovedad; }
    public Novedad getNovedad() { return novedad; }
}
