package com.erp.acuicola.controller;

import com.erp.acuicola.entity.Piscina;
import com.erp.acuicola.repository.PiscinaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/piscinas")
@CrossOrigin(origins = "*")
public class PiscinaController {

    private final PiscinaRepository piscinaRepository;

    public PiscinaController(PiscinaRepository piscinaRepository) {
        this.piscinaRepository = piscinaRepository;
    }

    @GetMapping
    public ResponseEntity<List<Piscina>> listarTodas() {
        return ResponseEntity.ok(piscinaRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Piscina> crear(@RequestBody Piscina piscina) {
        Piscina nuevaPiscina = piscinaRepository.save(piscina);
        return ResponseEntity.ok(nuevaPiscina);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (!piscinaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        try {
            piscinaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            return ResponseEntity.status(409).body("No se puede eliminar la piscina porque tiene registros históricos asociados (muestreos o transferencias).");
        }
    }
}