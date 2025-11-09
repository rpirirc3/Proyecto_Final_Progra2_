package com.atletas.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Payroll {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Athlete athlete;

    private Integer totalEntrenamientos;
    private Double bonificacionExtranjero;
    private Double bonificacionMejora;
    private Double pagoTotal;

    private String mes; // YYYY-MM
}