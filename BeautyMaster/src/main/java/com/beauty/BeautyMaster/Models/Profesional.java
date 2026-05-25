package com.beauty.BeautyMaster.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profesional")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProfesional;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Debe proporcionar un formato de correo válido")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    @NotBlank(message = "El estado es obligatorio")
    private String estado = "Activo";

    @OneToMany(mappedBy = "profesional", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Citas> citasProfesional = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "profesional_servicio",
            joinColumns = @JoinColumn(name = "id_profesional"),
            inverseJoinColumns = @JoinColumn(name = "id_servicio")
    )
    @JsonIgnoreProperties("profesionales")
    private List<Servicios> servicios = new ArrayList<>();

    // 🌟 CORREGIDO: Eliminado @JsonIgnore para que React pueda leer este valor
    @Transient
    private Double ingresosMensuales = 0.0;

    public Profesional() {
    }

    public Profesional(Long idProfesional, String nombre, String email, String telefono, String especialidad, String estado) {
        this.idProfesional = idProfesional;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.estado = estado;
    }

    // GETTERS Y SETTERS
    public Long getIdProfesional() { return this.idProfesional; }
    public void setIdProfesional(Long idProfesional) { this.idProfesional = idProfesional; }

    public String getNombre() { return this.nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return this.telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEspecialidad() { return this.especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getEstado() { return this.estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<Citas> getCitas() { return this.citasProfesional; }
    public void setCitas(List<Citas> citas) { this.citasProfesional = citas; }

    public List<Servicios> getServicios() { return this.servicios; }
    public void setServicios(List<Servicios> servicios) { this.servicios = servicios; }

    public Double getIngresosMensuales() { return this.ingresosMensuales; }
    public void setIngresosMensuales(Double ingresosMensuales) { this.ingresosMensuales = ingresosMensuales; }
}