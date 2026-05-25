package com.beauty.BeautyMaster.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fecha;
    private String usuario;
    private String accion;
    private String detalles;
    private String ip;

    public Auditoria() {}

    public Auditoria(String usuario, String accion, String detalles, String ip) {
        this.usuario = usuario;
        this.accion = accion;
        this.detalles = detalles;
        this.ip = ip;
        this.fecha = java.time.LocalDateTime.now()
                .toString()
                .replace("T", " ")
                .substring(0, 19);
    }
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }

    public String getDetalles() { return detalles; }
    public void setDetalles(String detalles) { this.detalles = detalles; }

    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
}