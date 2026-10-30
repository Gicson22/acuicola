package com.erp.acuicola.controller;

import com.erp.acuicola.entity.Sector;
import com.erp.acuicola.repository.SectorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sectores")
@CrossOrigin(origins = "*") // Permite peticiones desde el Frontend en Angular
public class SectorController {

    private final SectorRepository sectorRepository;

    public SectorController(SectorRepository sectorRepository) {
        this.sectorRepository = sectorRepository;
    }

    // GET: Obtener todos los sectores
    @GetMapping
    public ResponseEntity<List<Sector>> listarTodos() {
        return ResponseEntity.ok(sectorRepository.findAll());
    }

    // POST: Crear un nuevo sector
    @PostMapping
    public ResponseEntity<Sector> crear(@RequestBody Sector sector) {
        Sector nuevoSector = sectorRepository.save(sector);
        return ResponseEntity.ok(nuevoSector);
    }
}