package com.beauty.BeautyMaster.Services;

import com.beauty.BeautyMaster.Models.Citas;
import com.beauty.BeautyMaster.Repositories.CitasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitasService {

    @Autowired
    private CitasRepository citasRepository;

    public List<Citas> listar() {
        return citasRepository.findAll();
    }

    public Citas obtenerPorId(Long id) {
        return citasRepository.findById(id).orElse(null);
    }

    public Citas agendar(Citas cita) {

        if (cita.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("No puedes agendar una cita en una fecha u hora pasada.");
        }

        List<Citas> todas = citasRepository.findAll();
        boolean ocupado = todas.stream().anyMatch(c ->
                c.getProfesional().getIdProfesional().equals(cita.getProfesional().getIdProfesional()) &&
                        c.getFechaHora().isEqual(cita.getFechaHora()) &&
                        !c.getEstado().equals("CANCELADA") // Si está cancelada, la hora está libre
        );

        if (ocupado) {
            throw new RuntimeException("El especialista ya tiene una cita agendada para ese momento.");
        }

        return citasRepository.save(cita);
    }

    public Citas actualizar(Long id, Citas cita) {
        if (citasRepository.existsById(id)) {
            cita.setIdCita(id);
            return citasRepository.save(cita);
        }
        return null;
    }

    public void eliminar(Long id) {
        citasRepository.deleteById(id);
    }
}