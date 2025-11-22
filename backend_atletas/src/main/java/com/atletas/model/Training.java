package com.atletas.model;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
public class Training {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private String tipo;
    private Double valor;
    private String ubicacion;
    private String pais;

    @ManyToOne
    @JoinColumn(name = "athlete_id")
    @JsonIgnore
    private Athlete athlete;

}