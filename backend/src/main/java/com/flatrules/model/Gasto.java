package com.flatrules.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Tabla gasto: un pago hecho por un usuario para el piso (RN5).
 * El reparto no se guarda: se calcula (importe / personas del piso).
 */
@Entity
@Table(name = "gasto")
public class Gasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gasto")
    private Integer id;

    // N gastos -> 1 piso ("es de")
    @ManyToOne
    @JoinColumn(name = "id_piso", nullable = false)
    private Piso piso;

    // N gastos -> 1 usuario ("lo pagó")
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 120)
    private String concepto;

    // DECIMAL(10,2): dinero con 2 decimales
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal importe;

    @Column(nullable = false)
    private LocalDate fecha;

    public Gasto() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Piso getPiso() { return piso; }
    public void setPiso(Piso piso) { this.piso = piso; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }

    public BigDecimal getImporte() { return importe; }
    public void setImporte(BigDecimal importe) { this.importe = importe; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
