package com.beauty.BeautyMaster.Repositories;

import com.beauty.BeautyMaster.Models.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {

    List<Profesional> findByServiciosIdServicio(Long idServicio);

    @Query("SELECT COALESCE(SUM(s.precio), 0.0) FROM Citas c " +
            "JOIN c.servicio s " +
            "WHERE c.profesional.idProfesional = :idProfesional " +
            "AND c.fechaHora BETWEEN :inicio AND :fin " +
            "AND UPPER(c.estado) != 'CANCELADA'")
    Double calcularIngresosMensuales(
            @Param("idProfesional") Long idProfesional,
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin
    );
}