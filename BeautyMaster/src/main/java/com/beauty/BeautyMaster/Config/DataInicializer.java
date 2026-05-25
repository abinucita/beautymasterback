package com.beauty.BeautyMaster.Config;

import com.beauty.BeautyMaster.Models.Usuario;
import com.beauty.BeautyMaster.Repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class DataInicializer {

    // ==========================================================
    // 1. GENERACIÓN AUTOMÁTICA DE DATOS INICIALES
    // ==========================================================
    @Bean
    CommandLineRunner initDatabase(UsuarioRepository repo) {
        return args -> {
            // Si el correo del admin no existe, lo creamos de una
            if (!repo.existsByEmail("admin@beautymaster.com")) {
                Usuario admin = new Usuario();
                admin.setNombre("Administrador");
                admin.setEmail("admin@beautymaster.com");
                admin.setPassword("admin123"); // Texto plano directo
                admin.setTelefono("3001234567");
                admin.setRol("ADMIN");

                repo.save(admin);
                System.out.println("🚀 [INFO] ¡Admin creado automáticamente: admin@beautymaster.com / admin123");
            }
        };
    }

    // ==========================================================
    // 2. CONFIGURACIÓN GLOBAL DE CORS (CONEXIÓN CON REACT)
    // ==========================================================
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Abre todas las rutas (/api/profesionales, /api/usuarios, etc.)
                        .allowedOrigins("http://localhost:5173") // El puerto de tu React
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Permite peticiones de todo tipo
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}