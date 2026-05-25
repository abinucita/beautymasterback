package com.beauty.BeautyMaster.Controllers;

import com.beauty.BeautyMaster.Models.Auditoria;
import com.beauty.BeautyMaster.Models.Usuario;
import com.beauty.BeautyMaster.Services.AuditoriaService; // 🌟 Conectamos tu servicio de auditoría
import com.beauty.BeautyMaster.Services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @Autowired
    private AuditoriaService auditService;

    // Listar todos los usuarios
    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    // Obtener un usuario por su ID
    @GetMapping("/{id}")
    public Usuario obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // Registrar (Crear público - Clientes)
    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario) {
        try {
            if (usuario.getEmail() != null && usuario.getEmail().toLowerCase().contains("@beautymaster")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "Los usuarios con el dominio @beautymaster no pueden registrarse con el rol de CLIENTE."));
            }

            usuario.setRol("CLIENTE");
            Usuario nuevoUsuario = service.guardar(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // Crear usuario desde el panel de Admin
    @PostMapping
    public ResponseEntity<?> crearUsuarioDesdeAdmin(@Valid @RequestBody Usuario usuario) {
        try {
            if (usuario.getRol() == null || usuario.getRol().isEmpty()) {
                usuario.setRol("CLIENTE");
            }

            if ("CLIENTE".equals(usuario.getRol()) && usuario.getEmail() != null && usuario.getEmail().toLowerCase().contains("@beautymaster")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "No se permite asignar el rol CLIENTE a correos con el dominio corporativo @beautymaster."));
            }

            Usuario nuevoUsuario = service.guardar(usuario);

            auditService.guardar(new Auditoria(
                    "Admin_Beauty",
                    "CREAR_USUARIO",
                    "Se creó el usuario: " + nuevoUsuario.getNombre() + " con rol: " + nuevoUsuario.getRol(),
                    "127.0.0.1"
            ));

            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        try {
            String email = credenciales.get("email");
            String password = credenciales.get("password");

            Usuario u = service.login(email, password);
            return ResponseEntity.ok(u);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // Actualizar (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Usuario datosEntrantes) {
        try {
            // 1. Buscamos el usuario actual en la base de datos
            Usuario usuarioExistente = service.obtenerPorId(id);
            if (usuarioExistente == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "El usuario con ID " + id + " no existe."));
            }

            String nuevoRol = datosEntrantes.getRol();
            String nuevoEmail = datosEntrantes.getEmail();

            if ("CLIENTE".equals(nuevoRol) && nuevoEmail != null && nuevoEmail.toLowerCase().contains("@beautymaster")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "No se permite actualizar a un CLIENTE con el dominio corporativo @beautymaster."));
            }

            usuarioExistente.setNombre(datosEntrantes.getNombre());
            usuarioExistente.setEmail(datosEntrantes.getEmail());
            usuarioExistente.setRol(datosEntrantes.getRol());

            if (datosEntrantes.getPassword() != null && !datosEntrantes.getPassword().trim().isEmpty()) {
                usuarioExistente.setPassword(datosEntrantes.getPassword());
            }

            Usuario usuarioActualizado = service.guardar(usuarioExistente);

            auditService.guardar(new Auditoria(
                    "Admin_Beauty",
                    "EDITAR_USUARIO",
                    "Se actualizaron los datos del usuario ID: " + id + " (" + usuarioActualizado.getNombre() + ")",
                    "127.0.0.1"
            ));

            return ResponseEntity.ok(usuarioActualizado);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // Eliminar (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);

            auditService.guardar(new Auditoria(
                    "Admin_Beauty",
                    "ELIMINAR_USUARIO",
                    "Se eliminó permanentemente al usuario con ID: " + id,
                    "127.0.0.1"
            ));

            return ResponseEntity.ok("Usuario eliminado correctamente");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "No se pudo eliminar: " + ex.getMessage()));
        }
    }
}