package com.beauty.BeautyMaster.Controllers;

import com.beauty.BeautyMaster.Models.Citas;
import com.beauty.BeautyMaster.Services.CitasService;
import com.beauty.BeautyMaster.Repositories.ServiciosRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin(origins = "http://localhost:5173")
public class CitasController {

    @Autowired
    private CitasService service;

    @Autowired
    private ServiciosRepository serviciosRepo;

    @GetMapping("/hoy/contador")
    public long contarCitasHoy() {
        LocalDate hoy = LocalDate.now();
        return service.listar().stream()
                .filter(cita -> cita.getFechaHora() != null && cita.getFechaHora().toLocalDate().equals(hoy))
                .count();
    }

    @GetMapping("/manana/contador")
    public long contarCitasManana() {
        LocalDate manana = LocalDate.now().plusDays(1);
        return service.listar().stream()
                .filter(cita -> cita.getFechaHora() != null && cita.getFechaHora().toLocalDate().equals(manana))
                .count();
    }

    @GetMapping("/ingresos/mes")
    public double obtenerIngresosMes() {
        LocalDate hoy = LocalDate.now();

        return service.listar().stream()
                .filter(cita -> cita.getFechaHora() != null &&
                        cita.getFechaHora().getYear() == hoy.getYear() &&
                        cita.getFechaHora().getMonth() == hoy.getMonth())
                .mapToDouble(cita -> cita.getServicio().getPrecio())
                .sum();
    }


    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstadoCita(@PathVariable Long id, @RequestBody Map<String, String> datos) {
        try {
            Citas cita = service.obtenerPorId(id);
            if (cita == null) {
                return ResponseEntity.notFound().build();
            }

            String nuevoEstado = datos.get("estado");
            if (nuevoEstado == null || nuevoEstado.isBlank()) {
                return ResponseEntity.badRequest().body("El campo 'estado' es requerido.");
            }

            cita.setEstado(nuevoEstado.toUpperCase());

            Citas actualizada = service.actualizar(id, cita);
            return ResponseEntity.ok(actualizada);

        } catch (Exception e) {
            System.err.println("Error al actualizar estado de la cita: " + e.getMessage());
            return ResponseEntity.badRequest().body("No se pudo cambiar el estado: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/reagendar")
    public ResponseEntity<?> reagendarCita(@PathVariable Long id, @RequestBody Map<String, String> datos) {
        try {
            Citas cita = service.obtenerPorId(id);
            if (cita == null) {
                return ResponseEntity.notFound().build();
            }

            String fechaStr = datos.get("fecha");
            String horaStr = datos.get("hora");

            if (horaStr.length() == 5) {
                horaStr += ":00";
            }

            LocalDateTime nuevaFechaHora = LocalDateTime.parse(fechaStr + "T" + horaStr);
            cita.setFechaHora(nuevaFechaHora);

            // Buscar el servicio por su nombre de texto y reasignarlo
            String nombreServicio = datos.get("servicio");
            if (nombreServicio != null && !nombreServicio.isBlank()) {
                serviciosRepo.findAll().stream()
                        .filter(s -> s.getNombre().equalsIgnoreCase(nombreServicio))
                        .findFirst()
                        .ifPresent(cita::setServicio);
            }

            cita.setEstado("PENDIENTE");

            Citas actualizada = service.actualizar(id, cita);
            return ResponseEntity.ok(actualizada);

        } catch (Exception e) {
            System.err.println("Error al reagendar cita: " + e.getMessage());
            return ResponseEntity.badRequest().body("No se pudo reagendar la cita: " + e.getMessage());
        }
    }


    @GetMapping
    public List<Citas> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Citas> obtenerPorId(@PathVariable Long id) {
        Citas cita = service.obtenerPorId(id);
        return cita != null ? ResponseEntity.ok(cita) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crearCita(@Valid @RequestBody Citas cita) {
        try {
            Citas nuevaCita = service.agendar(cita);
            return ResponseEntity.ok(nuevaCita);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Citas> actualizar(@PathVariable Long id, @Valid @RequestBody Citas cita) {
        Citas actualizada = service.actualizar(id, cita);
        return actualizada != null ? ResponseEntity.ok(actualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Cita eliminada correctamente");
    }
}