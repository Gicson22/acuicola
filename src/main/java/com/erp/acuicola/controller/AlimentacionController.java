package com.erp.acuicola.controller;

import com.erp.acuicola.entity.Alimentacion;
import com.erp.acuicola.repository.AlimentacionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alimentaciones")
@CrossOrigin(origins = "*")
public class AlimentacionController {

    private final AlimentacionRepository alimentacionRepository;

    public AlimentacionController(AlimentacionRepository alimentacionRepository) {
        this.alimentacionRepository = alimentacionRepository;
    }

    @GetMapping
    public ResponseEntity<List<Alimentacion>> listarTodas() {
        return ResponseEntity.ok(alimentacionRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Alimentacion> registrar(@RequestBody Alimentacion alimentacion) {
        Alimentacion nuevaAlimentacion = alimentacionRepository.save(alimentacion);
        return ResponseEntity.ok(nuevaAlimentacion);
    }
}