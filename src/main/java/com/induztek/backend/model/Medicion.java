package com.induztek.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "tabla_mediciones")
public class Medicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "El equipo es obligatorio")
    @Positive(message = "El id del equipo debe ser positivo")
    @Column(name = "equipo_id", nullable = false)
    private Integer equipoId;

    @NotNull(message = "El valor medido es obligatorio")
    @Column(name = "valor_medido", nullable = false)
    private Double valor;

    @NotBlank(message = "La unidad de medida es obligatoria")
    @Column(name = "unidad_medida", nullable = false)
    private String unidad;

    @NotBlank(message = "La fecha es obligatoria")
    @Column(name = "fecha_registro", nullable = false)
    private String fecha;

    @Column(name = "observaciones", nullable = false)
    private String observaciones = "";

    @Column(name = "foto_uri", nullable = false)
    private String fotoUri = "";

    @NotNull(message = "El id de usuario es obligatorio")
    @Column(name = "usuario_id", nullable = false)
    private Integer usuarioId = 0;

    @Column(name = "tecnico_nombre", nullable = false)
    private String tecnicoNombre = "Técnico General";

    public Medicion() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getEquipoId() { return equipoId; }
    public void setEquipoId(Integer equipoId) { this.equipoId = equipoId; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getFotoUri() { return fotoUri; }
    public void setFotoUri(String fotoUri) { this.fotoUri = fotoUri; }

    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public String getTecnicoNombre() { return tecnicoNombre; }
    public void setTecnicoNombre(String tecnicoNombre) { this.tecnicoNombre = tecnicoNombre; }
}
