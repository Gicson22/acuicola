package com.erp.acuicola.repository;

import com.erp.acuicola.entity.Muestreo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MuestreoRepository extends JpaRepository<Muestreo, Integer> {
    List<Muestreo> findByPiscinaId(Integer piscinaId);
}