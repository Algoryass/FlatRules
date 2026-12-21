package com.flatrules.model;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Tabla tarea: una tarea de la casa asignada a un usuario (RN4).
 */
@Entity
@Table(name = "tarea")
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tarea")
    private Integer id;

    // N tareas -> 1 piso ("es de")
    @ManyToOne
    @JoinColumn(name = "id_piso", nullable = false)
    private Piso piso;

    // N tareas -> 1 usuario ("le toca a")
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(name = "fecha_limite")
    private LocalDate fechaLimite;

    @Column(nullable = false)
    private Boolean hecha = false;

    public Tarea() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Piso getPiso() { return piso; }
    public void setPiso(Piso piso) { this.piso = piso; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public LocalDate getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }

    public Boolean getHecha() { return hecha; }
    public void setHecha(Boolean hecha) { this.hecha = hecha; }
}
