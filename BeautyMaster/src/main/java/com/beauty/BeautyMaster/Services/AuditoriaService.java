package com.beauty.BeautyMaster.Services;

import com.beauty.BeautyMaster.Models.Auditoria;
import com.beauty.BeautyMaster.Repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditoriaService {

    @Autowired
    private AuditoriaRepository repo;

    public List<Auditoria> listar() {
        return repo.findAll();
    }

    public Auditoria guardar(Auditoria auditoria) {
        return repo.save(auditoria);
    }
}