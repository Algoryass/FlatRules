package com.flatrules.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Tabla votacion: una pregunta para decidir en grupo.
 */
@Entity
@Table(name = "votacion")
public class Votacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_votacion")
    private Integer id;

    // N votaciones -> 1 piso ("es de")
    @ManyToOne
    @JoinColumn(name = "id_piso", nullable = false)
    private Piso piso;

    @Column(nullable = false, length = 200)
    private String pregunta;

    @Column(name = "fecha_cierre")
    private LocalDate fechaCierre;

    // Una votación recibe muchos votos (lado inverso: la FK está en voto)
    @OneToMany(mappedBy = "votacion")
    private List<Voto> votos = new ArrayList<>();

    public Votacion() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Piso getPiso() { return piso; }
    public void setPiso(Piso piso) { this.piso = piso; }

    public String getPregunta() { return pregunta; }
    public void setPregunta(String pregunta) { this.pregunta = pregunta; }

    public LocalDate getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDate fechaCierre) { this.fechaCierre = fechaCierre; }

    public List<Voto> getVotos() { return votos; }
    public void setVotos(List<Voto> votos) { this.votos = votos; }
}
