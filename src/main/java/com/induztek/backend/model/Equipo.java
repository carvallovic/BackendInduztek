package com.induztek.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tabla_equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre del equipo es obligatorio")
    @Column(name = "nombre_equipo", nullable = false)
    private String nombre;

    @NotBlank(message = "El codigo del equipo es obligatorio")
    @Column(name = "codigo_equipo", nullable = false)
    private String codigo;

    @NotBlank(message = "La ubicacion del equipo es obligatoria")
    @Column(name = "ubicacion_equipo", nullable = false)
    private String ubicacion;

    @NotBlank(message = "El estado del equipo es obligatorio")
    @Column(name = "estado_equipo", nullable = false)
    private String estado = "Operativo";

    @NotNull(message = "El cliente es obligatorio")
    @Column(name = "cliente_id", nullable = false)
    private Integer clienteId = 0;

    @Column(name = "cliente_nombre", nullable = false)
    private String clienteNombre = "";

    public Equipo() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
}
