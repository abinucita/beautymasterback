package com.beauty.BeautyMaster.Repositories;

import com.beauty.BeautyMaster.Models.Servicios;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiciosRepository extends JpaRepository<Servicios, Long> {

    List<Servicios> findByNombre(String nombre);

    List<Servicios> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByNombre(String nombre);
}