package com.erp.acuicola.repository;

import com.erp.acuicola.entity.Alimentacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlimentacionRepository extends JpaRepository<Alimentacion, Integer> {
    List<Alimentacion> findByPiscinaId(Integer piscinaId);
}