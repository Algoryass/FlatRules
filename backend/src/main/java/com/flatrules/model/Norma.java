package com.flatrules.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Tabla norma: una regla de convivencia del piso.
 */
@Entity
@Table(name = "norma")
public class Norma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_norma")
    private Integer id;

    // N normas -> 1 piso ("pertenece a")
    @ManyToOne
    @JoinColumn(name = "id_piso", nullable = false)
    private Piso piso;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede tener más de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // propuesta o aceptada
    @NotBlank(message = "Elige un estado")
    @Column(nullable = false, length = 15)
    private String estado;

    public Norma() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Piso getPiso() { return piso; }
    public void setPiso(Piso piso) { this.piso = piso; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
