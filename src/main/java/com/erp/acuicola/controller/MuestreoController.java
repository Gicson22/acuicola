package com.erp.acuicola.controller;

import com.erp.acuicola.entity.Muestreo;
import com.erp.acuicola.repository.MuestreoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/muestreos")
@CrossOrigin(origins = "*")
public class MuestreoController {

    private final MuestreoRepository muestreoRepository;

    public MuestreoController(MuestreoRepository muestreoRepository) {
        this.muestreoRepository = muestreoRepository;
    }

    @GetMapping
    public ResponseEntity<List<Muestreo>> listarTodos() {
        return ResponseEntity.ok(muestreoRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Muestreo> registrar(@RequestBody Muestreo muestreo) {
        Muestreo nuevoMuestreo = muestreoRepository.save(muestreo);
        return ResponseEntity.ok(nuevoMuestreo);
    }
}