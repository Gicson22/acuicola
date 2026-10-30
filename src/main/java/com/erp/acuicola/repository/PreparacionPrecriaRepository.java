package com.erp.acuicola.repository;

import com.erp.acuicola.entity.PreparacionPrecria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PreparacionPrecriaRepository extends JpaRepository<PreparacionPrecria, Integer> {
    List<PreparacionPrecria> findByPiscinaId(Integer piscinaId);
}