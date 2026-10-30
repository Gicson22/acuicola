package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "preparacion_precrias")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PreparacionPrecria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piscina_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Piscina piscina;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_estimada_llegada", nullable = false)
    private LocalDate fechaEstimadaLlegada;

    @Column(name = "insumos_utilizados", columnDefinition = "TEXT")
    private String insumosUtilizados;

    @Column(length = 50)
    private String estado; // Pendiente, Preparada, En Ciclo
}