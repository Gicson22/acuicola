package com.erp.acuicola.controller;

import com.erp.acuicola.entity.CalidadAgua;
import com.erp.acuicola.repository.CalidadAguaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calidad-agua")
@CrossOrigin(origins = "*")
public class CalidadAguaController {

    private final CalidadAguaRepository calidadAguaRepository;

    public CalidadAguaController(CalidadAguaRepository calidadAguaRepository) {
        this.calidadAguaRepository = calidadAguaRepository;
    }

    @GetMapping
    public ResponseEntity<List<CalidadAgua>> listarTodas() {
        return ResponseEntity.ok(calidadAguaRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<CalidadAgua> registrar(@RequestBody CalidadAgua calidadAgua) {
        CalidadAgua nuevoRegistro = calidadAguaRepository.save(calidadAgua);
        return ResponseEntity.ok(nuevoRegistro);
    }
}