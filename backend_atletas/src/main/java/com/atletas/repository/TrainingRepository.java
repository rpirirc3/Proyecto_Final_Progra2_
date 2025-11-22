package com.atletas.repository;

import com.atletas.model.Training;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingRepository extends JpaRepository<Training, Long> {

    // Devuelve todos los entrenamientos de un atleta específico
    List<Training> findByAthleteId(Long athleteId);
}
