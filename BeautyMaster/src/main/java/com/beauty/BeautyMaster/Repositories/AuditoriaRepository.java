package com.beauty.BeautyMaster.Repositories;

import com.beauty.BeautyMaster.Models.Auditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
}