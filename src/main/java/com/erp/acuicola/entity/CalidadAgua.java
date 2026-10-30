package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "calidad_agua")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CalidadAgua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscina;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "oxigeno_disuelto", nullable = false, precision = 5, scale = 2)
    private BigDecimal oxigenoDisuelto; // En mg/L (ppm)

    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal ph; // Rango de pH

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal temperatura; // En °C

    @Column(precision = 6, scale = 2)
    private BigDecimal salinidad; // En PSU o ppt
}