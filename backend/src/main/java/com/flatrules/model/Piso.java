package com.flatrules.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Tabla piso: el piso compartido. Todo lo demás depende de él.
 */
@Entity
@Table(name = "piso")
public class Piso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_piso")
    private Integer id;

    @NotBlank(message = "El nombre del piso es obligatorio")
    @Size(max = 80, message = "El nombre no puede tener más de 80 caracteres")
    @Column(nullable = false, length = 80)
    private String nombre;

    @Size(max = 150, message = "La dirección no puede tener más de 150 caracteres")
    @Column(length = 150)
    private String direccion;

    // Si se deja vacío, el servicio genera uno automáticamente
    @Size(max = 10, message = "El código de invitación tiene como máximo 10 caracteres")
    @Column(name = "codigo_invitacion", nullable = false, unique = true, length = 10)
    private String codigoInvitacion;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;

    // Un piso tiene muchos usuarios (lado inverso: la FK está en usuario)
    @OneToMany(mappedBy = "piso")
    private List<Usuario> usuarios = new ArrayList<>();

    public Piso() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCodigoInvitacion() { return codigoInvitacion; }
    public void setCodigoInvitacion(String codigoInvitacion) { this.codigoInvitacion = codigoInvitacion; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public List<Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuario> usuarios) { this.usuarios = usuarios; }
}
