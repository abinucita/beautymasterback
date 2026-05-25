package com.beauty.BeautyMaster.Models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "citas")
public class Citas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;

    @NotNull(message = "La fecha y hora son obligatorias")
    @FutureOrPresent(message = "La cita debe ser en el presente o futuro")
    private LocalDateTime fechaHora;

    @NotBlank(message = "El estado es obligatorio")
    private String estado = "PENDIENTE";

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_usuario", nullable = false)
    @JsonIgnoreProperties("citas")
    private Usuario cliente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_servicio", nullable = false)
    @JsonIgnoreProperties("citas")
    private Servicios servicio;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_profesional", nullable = false)
    @JsonIgnoreProperties("citas")
    private Profesional profesional;

    public Citas() {}

    public Citas(Long idCita, LocalDateTime fechaHora, String estado,
                 Usuario cliente, Servicios servicio, Profesional profesional) {
        this.idCita = idCita;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.cliente = cliente;
        this.servicio = servicio;
        this.profesional = profesional;
    }

    // Getters y Setters...
    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Usuario getCliente() { return cliente; }
    public void setCliente(Usuario cliente) { this.cliente = cliente; }
    public Servicios getServicio() { return servicio; }
    public void setServicio(Servicios servicio) { this.servicio = servicio; }
    public Profesional getProfesional() { return profesional; }
    public void setProfesional(Profesional profesional) { this.profesional = profesional; }
}