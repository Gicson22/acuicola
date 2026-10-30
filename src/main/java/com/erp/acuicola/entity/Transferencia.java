package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transferencias")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_origen_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscinaOrigen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_destino_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscinaDestino;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "cantidad_animales", nullable = false)
    private Long cantidadAnimales;

    @Column(name = "biomasa_trasladada", nullable = false, precision = 8, scale = 2)
    private BigDecimal biomasaTrasladada; // En kg

    @Column(length = 255)
    private String observaciones;
}