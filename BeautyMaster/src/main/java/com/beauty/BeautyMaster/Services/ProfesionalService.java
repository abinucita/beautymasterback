package com.beauty.BeautyMaster.Services;

import com.beauty.BeautyMaster.Models.Profesional;
import com.beauty.BeautyMaster.Repositories.ProfesionalRepository;
import com.beauty.BeautyMaster.Repositories.ServiciosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProfesionalService {

    @Autowired
    private ProfesionalRepository repo;

    @Autowired
    private ServiciosRepository serviciosRepo;

    private LocalDateTime getInicioMes() {
        return LocalDate.now().withDayOfMonth(1).atStartOfDay();
    }

    private LocalDateTime getFinMes() {
        LocalDate hoy = LocalDate.now();
        return hoy.withDayOfMonth(hoy.lengthOfMonth()).atTime(LocalTime.MAX);
    }

    public List<Profesional> listar() {
        List<Profesional> profesionales = repo.findAll();
        LocalDateTime inicio = getInicioMes();
        LocalDateTime fin = getFinMes();

        for (Profesional p : profesionales) {
            try {
                Double ingresos = repo.calcularIngresosMensuales(p.getIdProfesional(), inicio, fin);
                p.setIngresosMensuales(ingresos != null ? ingresos : 0.0);
            } catch (Exception e) {
                System.err.println("Error calculando ingresos para profesional ID " + p.getIdProfesional() + ": " + e.getMessage());
                p.setIngresosMensuales(0.0);
            }
        }
        return profesionales;
    }

    public Profesional obtenerPorId(Long id) {
        Profesional profesional = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesional no encontrado"));
        try {
            Double ingresos = repo.calcularIngresosMensuales(profesional.getIdProfesional(), getInicioMes(), getFinMes());
            profesional.setIngresosMensuales(ingresos != null ? ingresos : 0.0);
        } catch (Exception e) {
            profesional.setIngresosMensuales(0.0);
        }
        return profesional;
    }

    public Profesional guardar(Profesional profesional) {
        if (profesional.getEspecialidad() == null || profesional.getEspecialidad().isBlank()) {
            throw new RuntimeException("La especialidad es obligatoria");
        }

        if (profesional.getServicios() != null && !profesional.getServicios().isEmpty()) {
            List<com.beauty.BeautyMaster.Models.Servicios> serviciosValidados = new ArrayList<>();
            for (com.beauty.BeautyMaster.Models.Servicios s : profesional.getServicios()) {
                serviciosRepo.findById(s.getIdServicio()).ifPresent(serviciosValidados::add);
            }
            profesional.setServicios(serviciosValidados);
        }
        return repo.save(profesional);
    }

    public Profesional actualizar(Long id, Profesional profesional) {
        obtenerPorId(id);
        profesional.setIdProfesional(id);

        if (profesional.getServicios() != null) {
            List<com.beauty.BeautyMaster.Models.Servicios> serviciosValidados = new ArrayList<>();
            for (com.beauty.BeautyMaster.Models.Servicios s : profesional.getServicios()) {
                serviciosRepo.findById(s.getIdServicio()).ifPresent(serviciosValidados::add);
            }
            profesional.setServicios(serviciosValidados);
        }
        return repo.save(profesional);
    }

    public void eliminar(Long id) {
        obtenerPorId(id);
        repo.deleteById(id);
    }

    public List<Profesional> listarPorServicio(Long idServicio) {
        List<Profesional> profesionales = repo.findByServiciosIdServicio(idServicio);
        LocalDateTime inicio = getInicioMes();
        LocalDateTime fin = getFinMes();

        for (Profesional p : profesionales) {
            try {
                Double ingresos = repo.calcularIngresosMensuales(p.getIdProfesional(), inicio, fin);
                p.setIngresosMensuales(ingresos != null ? ingresos : 0.0);
            } catch (Exception e) {
                p.setIngresosMensuales(0.0);
            }
        }
        return profesionales;
    }

    public Profesional cambiarEstado(Long id) {
        Profesional profesional = obtenerPorId(id);
        if ("Activo".equalsIgnoreCase(profesional.getEstado())) {
            profesional.setEstado("Inactivo");
        } else {
            profesional.setEstado("Activo");
        }
        return repo.save(profesional);
    }
}