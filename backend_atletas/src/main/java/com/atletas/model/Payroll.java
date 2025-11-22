package com.atletas.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atleta al que pertenece esta fila de planilla
    @ManyToOne
    @JoinColumn(name = "athlete_id")
    private Athlete athlete;

    // Año y mes de la planilla
    private int year;
    private int month;

    // Componentes del pago
    private double basePay;
    private double foreignBonus;
    private double bestMarkBonus;
    private double totalPay;
}
