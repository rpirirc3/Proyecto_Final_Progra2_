package com.atletas.dto;

import lombok.Data;

@Data
public class AthleteStatsDto {

    private Long athleteId;
    private String nombre;
    private String disciplina;

    private long totalEntrenamientos;
    private double promedioValor;
    private double mejorMarca;
    private double peorMarca;

    private long totalNacionales;
    private long totalInternacionales;
    private double promedioNacionales;
    private double promedioInternacionales;
}
