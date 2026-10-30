package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "alimentaciones")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Alimentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscina;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "tipo_alimento", nullable = false, length = 100)
    private String tipoAlimento; // Ej: Ración 35% proteína, Iniciador, etc.

    @Column(name = "cantidad_kg", nullable = false, precision = 7, scale = 2)
    private BigDecimal cantidadKg;

    @Column(name = "numero_raciones", nullable = false)
    private Integer numeroRaciones; // Número de frecuencias al día
}