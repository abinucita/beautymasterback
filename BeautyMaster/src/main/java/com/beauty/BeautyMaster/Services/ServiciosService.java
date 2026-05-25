package com.beauty.BeautyMaster.Services;

import com.beauty.BeautyMaster.Models.Servicios;
import com.beauty.BeautyMaster.Repositories.ServiciosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiciosService {

    @Autowired
    private ServiciosRepository repo;

    public List<Servicios> listar() {
        return repo.findAll();
    }

    public Servicios obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
    }

    public Servicios guardar(Servicios servicio) {
        if (repo.existsByNombre(servicio.getNombre())) {
            throw new RuntimeException("El servicio ya existe con ese nombre");
        }
        return repo.save(servicio);
    }

    public Servicios actualizar(Long id, Servicios servicio) {
        obtenerPorId(id);
        servicio.setIdServicio(id);
        return repo.save(servicio);
    }

    public void eliminar(Long id) {
        Servicios servicio = obtenerPorId(id);

        if (servicio.getCitas() != null && !servicio.getCitas().isEmpty()) {
            throw new IllegalStateException("No puedes eliminar este servicio porque tiene citas agendadas.");
        }

        repo.deleteById(id);
    }
}