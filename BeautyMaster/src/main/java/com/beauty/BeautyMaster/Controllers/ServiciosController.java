package com.beauty.BeautyMaster.Controllers;

import com.beauty.BeautyMaster.Models.Servicios;
import com.beauty.BeautyMaster.Services.ServiciosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/servicios")
public class ServiciosController {

    @Autowired
    private ServiciosService service;

    @GetMapping
    public List<Servicios> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Servicios obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    public Servicios guardar(@RequestBody Servicios servicio) {
        return service.guardar(servicio);
    }

    @PutMapping("/{id}")
    public Servicios actualizar(@PathVariable Long id, @RequestBody Servicios servicio) {
        return service.actualizar(id, servicio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok().body(Map.of("message", "Servicio eliminado correctamente"));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}