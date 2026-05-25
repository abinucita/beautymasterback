package com.beauty.BeautyMaster.Repositories;

import com.beauty.BeautyMaster.Models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    //Buscar usuario por email (login)
    Optional<Usuario> findByEmail(String email);

    //  Validar si ya existe ese correo
    boolean existsByEmail(String email);

    //  Buscar usuarios por rol
    List<Usuario> findByRol(String rol);
}