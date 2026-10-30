package com.erp.acuicola.repository;

import com.erp.acuicola.entity.Piscina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PiscinaRepository extends JpaRepository<Piscina, Integer> {
    List<Piscina> findBySectorId(Integer sectorId);
}