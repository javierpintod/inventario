package com.proyecto.inventario.domain.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "verificaciones", uniqueConstraints = {
    @UniqueConstraint(name = "uk_ambiente_fecha_franja", columnNames = {"ambiente_id", "fecha", "franja"})
})
public class Verificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ambiente_id", nullable = false)
    private Ambiente ambiente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "instructor_id", nullable = false)
    private Instructor instructor;

    @Column(nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private FranjaVerificacion franja;

    @Column(name = "hora_inicio", nullable = false)
    private OffsetDateTime horaInicio = OffsetDateTime.now();

    @Column(name = "hora_fin")
    private OffsetDateTime horaFin;

    @Column(name = "total_bienes_ambiente", nullable = false)
    private Integer totalBienesAmbiente;

    @Column(name = "bienes_conformes", nullable = false)
    private Integer bienesConformes = 0;

    @Column(name = "bienes_con_novedad", nullable = false)
    private Integer bienesConNovedad = 0;

    @Column(name = "observaciones_generales", columnDefinition = "TEXT")
    private String observacionesGenerales;

    @Column(name = "firma_digital_instructor", length = 255)
    private String firmaDigitalInstructor;

    @OneToMany(mappedBy = "verificacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVerificacion> detalles = new ArrayList<>();

    protected Verificacion() {}

    public Verificacion(Ambiente ambiente, Instructor instructor, LocalDate fecha, FranjaVerificacion franja,
                        Integer totalBienesAmbiente, String observacionesGenerales, String firmaDigitalInstructor) {
        this.ambiente = ambiente;
        this.instructor = instructor;
        this.fecha = fecha != null ? fecha : LocalDate.now();
        this.franja = franja;
        this.totalBienesAmbiente = totalBienesAmbiente;
        this.observacionesGenerales = observacionesGenerales;
        this.firmaDigitalInstructor = firmaDigitalInstructor;
        this.horaInicio = OffsetDateTime.now();
    }

    public void agregarDetalle(DetalleVerificacion detalle) {
        detalles.add(detalle);
        detalle.setVerificacion(this);
        recalcularTotales();
    }

    public void recalcularTotales() {
        this.bienesConNovedad = (int) detalles.stream().filter(DetalleVerificacion::getTieneNovedad).count();
        this.bienesConformes = detalles.size() - this.bienesConNovedad;
    }

    public Long getId() { return id; }
    public Ambiente getAmbiente() { return ambiente; }
    public Instructor getInstructor() { return instructor; }
    public LocalDate getFecha() { return fecha; }
    public FranjaVerificacion getFranja() { return franja; }
    public OffsetDateTime getHoraInicio() { return horaInicio; }
    public OffsetDateTime getHoraFin() { return horaFin; }
    public void setHoraFin(OffsetDateTime horaFin) { this.horaFin = horaFin; }
    public Integer getTotalBienesAmbiente() { return totalBienesAmbiente; }
    public Integer getBienesConformes() { return bienesConformes; }
    public Integer getBienesConNovedad() { return bienesConNovedad; }
    public String getObservacionesGenerales() { return observacionesGenerales; }
    public String getFirmaDigitalInstructor() { return firmaDigitalInstructor; }
    public List<DetalleVerificacion> getDetalles() { return detalles; }
}
