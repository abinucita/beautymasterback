package com.beauty.BeautyMaster.Controllers;

import com.beauty.BeautyMaster.Models.Auditoria;
import com.beauty.BeautyMaster.Models.Profesional;
import com.beauty.BeautyMaster.Services.AuditoriaService;
import com.beauty.BeautyMaster.Services.ProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalController {

    @Autowired
    private ProfesionalService service;

    @Autowired
    private AuditoriaService auditService;

    @GetMapping
    public List<Profesional> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Profesional obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @GetMapping("/por-servicio/{idServicio}")
    public List<Profesional> listarPorServicio(@PathVariable Long idServicio) {
        return service.listarPorServicio(idServicio);
    }

    @PutMapping("/{id}/cambiar-estado")
    public Profesional cambiarEstado(@PathVariable Long id) {
        Profesional modificado = service.cambiarEstado(id);

        auditService.guardar(new Auditoria(
                "Admin_Beauty",
                "MODIFICAR_ESTADO_PROFESIONAL",
                "Se alteró el estado del profesional '" + modificado.getNombre() + "' a: " + modificado.getEstado(),
                "127.0.0.1"
        ));

        return modificado;
    }

    @PostMapping
    public Profesional guardar(@RequestBody Profesional profesional) {
        Profesional creado = service.guardar(profesional);

        auditService.guardar(new Auditoria(
                "Admin_Beauty",
                "CREAR_PROFESIONAL",
                "Se registró al profesional: " + creado.getNombre() + " (Especialidad: " + creado.getEspecialidad() + ")",
                "127.0.0.1"
        ));

        return creado;
    }

    @PutMapping("/{id}")
    public Profesional actualizar(@PathVariable Long id, @RequestBody Profesional profesional) {
        Profesional actualizado = service.actualizar(id, profesional);

        auditService.guardar(new Auditoria(
                "Admin_Beauty",
                "EDITAR_PROFESIONAL",
                "Se modificaron los datos del profesional con ID: " + id + " - Nombre: " + actualizado.getNombre(),
                "127.0.0.1"
        ));

        return actualizado;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);

        auditService.guardar(new Auditoria(
                "Admin_Beauty",
                "ELIMINAR_PROFESIONAL",
                "Se eliminó permanentemente de la base de datos al profesional con ID: " + id,
                "127.0.0.1"
        ));

        return "Profesional eliminado";
    }
}