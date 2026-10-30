package com.erp.acuicola.controller;

import com.erp.acuicola.service.PreparacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/preparacion")
@CrossOrigin(origins = "*")
public class PreparacionController {

    private final PreparacionService preparacionService;

    public PreparacionController(PreparacionService preparacionService) {
        this.preparacionService = preparacionService;
    }

    @GetMapping("/calcular")
    public ResponseEntity<Map<String, Object>> calcular(
            @RequestParam Integer piscinaId,
            @RequestParam Long animales) {
        return ResponseEntity.ok(preparacionService.calcularInsumosPreparacion(piscinaId, animales));
    }
}