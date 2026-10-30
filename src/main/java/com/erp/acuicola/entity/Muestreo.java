package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "muestreos")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Muestreo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscina;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "peso_promedio", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoPromedio; // En gramos (g)

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal biomasa; // En kilogramos (kg)

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal supervivencia; // Porcentaje (%)

    @Column(name = "alimento_sugerido_dia", precision = 7, scale = 2)
    private BigDecimal alimentoSugeridoDia; // En kg
}