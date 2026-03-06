package com.autoband.autoband.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "modelos_producto", indexes = {
        @Index(name = "idx_modelos_producto_tipo", columnList = "tipo"),
        @Index(name = "idx_modelos_producto_qr", columnList = "qr")
})
public class ModeloProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String tipo;

    @Column(nullable = false, unique = true, length = 120)
    private String qr;

    @Column(nullable = false)
    private Integer pesoEsperado;

    @Column(nullable = false, length = 40)
    private String colorEsperado;

    @Column(nullable = false)
    private Integer alturaEsperada;

    @Column(nullable = false)
    private Boolean activo;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        if (activo == null) {
            activo = true;
        }
    }

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getQr() {
        return qr;
    }

    public void setQr(String qr) {
        this.qr = qr;
    }

    public Integer getPesoEsperado() {
        return pesoEsperado;
    }

    public void setPesoEsperado(Integer pesoEsperado) {
        this.pesoEsperado = pesoEsperado;
    }

    public String getColorEsperado() {
        return colorEsperado;
    }

    public void setColorEsperado(String colorEsperado) {
        this.colorEsperado = colorEsperado;
    }

    public Integer getAlturaEsperada() {
        return alturaEsperada;
    }

    public void setAlturaEsperada(Integer alturaEsperada) {
        this.alturaEsperada = alturaEsperada;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
