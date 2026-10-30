package com.erp.acuicola.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "piscinas")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Piscina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;

    @Column(nullable = false, length = 20)
    private String codigo; // Ej: PD001

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal hectareas;

    @Column(length = 30)
    private String funcion; // 'Precriadero', 'Producción', 'Vacía'

    @Column(name = "dias_preparacion_paro")
    private Integer diasPreparacionParo;

    @Column(length = 20)
    private String estado;
}