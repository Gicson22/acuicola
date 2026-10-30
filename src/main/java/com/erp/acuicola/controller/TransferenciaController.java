package com.erp.acuicola.controller;

import com.erp.acuicola.entity.Transferencia;
import com.erp.acuicola.repository.TransferenciaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transferencias")
@CrossOrigin(origins = "*")
public class TransferenciaController {

    private final TransferenciaRepository transferenciaRepository;

    public TransferenciaController(TransferenciaRepository transferenciaRepository) {
        this.transferenciaRepository = transferenciaRepository;
    }

    @GetMapping
    public ResponseEntity<List<Transferencia>> listarTodas() {
        return ResponseEntity.ok(transferenciaRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Transferencia> registrar(@RequestBody Transferencia transferencia) {
        Transferencia nuevaTransferencia = transferenciaRepository.save(transferencia);
        return ResponseEntity.ok(nuevaTransferencia);
    }
}