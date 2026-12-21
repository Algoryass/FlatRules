package com.flatrules.model;

import jakarta.persistence.*;

/**
 * Tabla voto: el sí/no de un usuario en una votación.
 * En la BBDD hay UNIQUE (id_votacion, id_usuario): nadie vota dos veces (RN6).
 */
@Entity
@Table(name = "voto")
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_voto")
    private Integer id;

    // N votos -> 1 votación ("responde a")
    @ManyToOne
    @JoinColumn(name = "id_votacion", nullable = false)
    private Votacion votacion;

    // N votos -> 1 usuario ("lo dio")
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // true = sí, false = no
    @Column(nullable = false)
    private Boolean respuesta;

    public Voto() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Votacion getVotacion() { return votacion; }
    public void setVotacion(Votacion votacion) { this.votacion = votacion; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Boolean getRespuesta() { return respuesta; }
    public void setRespuesta(Boolean respuesta) { this.respuesta = respuesta; }
}
