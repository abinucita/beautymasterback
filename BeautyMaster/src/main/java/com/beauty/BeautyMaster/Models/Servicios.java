package com.beauty.BeautyMaster.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
@Table(name = "servicios")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Servicios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idServicio;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 10000)
    private Double precio;

    @NotNull(message = "La duración es obligatoria")
    @Min(value = 5, message = "La duración mínima debe ser de 5 minutos")
    private Integer duracion;

    private String categoria;

    private String icon;

    // 🌟 CORRECCIÓN: Se quitó cascade = CascadeType.ALL para proteger las citas de borrados accidentales
    @OneToMany(mappedBy = "servicio")
    @JsonIgnoreProperties("servicio")
    private List<Citas> citas;

    @ManyToMany(mappedBy = "servicios")
    @JsonIgnore
    private List<Profesional> profesionales;

    // Constructor vacío obligatorio para JPA
    public Servicios() {}

    // Constructor completo
    public Servicios(Long idServicio, String nombre, String descripcion, Double precio, Integer duracion, String categoria, String icon, List<Citas> citas) {
        this.idServicio = idServicio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.duracion = duracion;
        this.categoria = categoria;
        this.icon = icon;
        this.citas = citas;
    }

    // --- GETTERS AND SETTERS ---

    public Long getIdServicio() { return idServicio; }
    public void setIdServicio(Long idServicio) { this.idServicio = idServicio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getDuracion() { return duracion; }
    public void setDuracion(Integer duracion) { this.duracion = duracion; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public List<Citas> getCitas() { return citas; }
    public void setCitas(List<Citas> citas) { this.citas = citas; }

    public List<Profesional> getProfesionales() { return profesionales; }
    public void setProfesionales(List<Profesional> profesionales) { this.profesionales = profesionales; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Servicios)) return false;
        Servicios s = (Servicios) o;
        return idServicio != null && idServicio.equals(s.idServicio);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}