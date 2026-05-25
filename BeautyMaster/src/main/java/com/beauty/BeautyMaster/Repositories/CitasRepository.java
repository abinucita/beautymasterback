package com.beauty.BeautyMaster.Repositories;

import com.beauty.BeautyMaster.Models.Citas;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface CitasRepository extends JpaRepository<Citas, Long> {

    // Buscar  por cliente
    List<Citas> findByClienteIdUsuario(Long idUsuario);

    //  Buscar  por servicio
    List<Citas> findByServicioIdServicio(Long idServicio);

    // Buscar  por estado
    List<Citas> findByEstado(String estado);

    // Buscar citas en  rango de fechas
    List<Citas> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);

    //  Validar cruce de horario por profesional
    boolean existsByFechaHoraAndProfesionalIdProfesional(
            LocalDateTime fechaHora,
            Long idProfesional
    );
}