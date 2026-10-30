package com.erp.acuicola.service;

import com.erp.acuicola.entity.PreparacionPrecria;
import com.erp.acuicola.entity.Piscina;
import com.erp.acuicola.repository.PiscinaRepository;
import com.erp.acuicola.repository.PreparacionPrecriaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

@Service
public class PreparacionService {

    private final PreparacionPrecriaRepository preparacionRepository;
    private final PiscinaRepository piscinaRepository;

    public PreparacionService(PreparacionPrecriaRepository preparacionRepository, PiscinaRepository piscinaRepository) {
        this.preparacionRepository = preparacionRepository;
        this.piscinaRepository = piscinaRepository;
    }

    public Map<String, Object> calcularInsumosPreparacion(Integer piscinaId, Long cantidadAnimales) {
        Piscina piscina = piscinaRepository.findById(piscinaId)
                .orElseThrow(() -> new RuntimeException("Piscina no encontrada"));

        BigDecimal hectareas = piscina.getHectareas();
        BigDecimal millonesLarvas = BigDecimal.valueOf(cantidadAnimales)
                .divide(BigDecimal.valueOf(1000000), 4, RoundingMode.HALF_UP);

        // Fórmulas del protocolo Omarsa (Chuzos)
        BigDecimal carbonacal = hectareas.multiply(BigDecimal.valueOf(10)); // 10 sacos/ha
        BigDecimal silicamPlus = hectareas.multiply(BigDecimal.valueOf(4));  // 4 sacos/ha
        BigDecimal melaza = hectareas.multiply(BigDecimal.valueOf(4));      // 4 sacos/ha
        BigDecimal biobacB = millonesLarvas.multiply(BigDecimal.valueOf(200)); // 200g / 1 millón
        BigDecimal saponina = hectareas.multiply(BigDecimal.valueOf(5));    // 5 kg/ha
        BigDecimal cloro = hectareas.multiply(BigDecimal.valueOf(5));       // 5 kg/ha

        Map<String, Object> resultado = new HashMap<>();
        resultado.put("piscina", piscina.getCodigo());
        resultado.put("hectareas", hectareas);
        resultado.put("animalesProgramados", cantidadAnimales);
        resultado.put("millonesLarvas", millonesLarvas);
        resultado.put("insumosRequeridos", Map.of(
                "carbonacalSacos", carbonacal,
                "silicamPlusSacos", silicamPlus,
                "melazaSacos", melaza,
                "biobacBiuatiosGramos", biobacB,
                "saponinaKg", saponina,
                "cloroKg", cloro
        ));

        return resultado;
    }
}