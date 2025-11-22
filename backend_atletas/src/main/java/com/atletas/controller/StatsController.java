package com.atletas.controller;

import com.atletas.dto.AthleteStatsDto;
import com.atletas.model.Athlete;
import com.atletas.model.Training;
import com.atletas.service.AthleteService;
import com.atletas.service.TrainingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estadisticas")
public class StatsController {

    private final AthleteService athleteService;
    private final TrainingService trainingService;

    public StatsController(AthleteService athleteService,
                           TrainingService trainingService) {
        this.athleteService = athleteService;
        this.trainingService = trainingService;
    }

    // ✔ GET /api/estadisticas/atleta/{id}
    // Estadísticas generales de un atleta
    @GetMapping("/atleta/{id}")
    public ResponseEntity<AthleteStatsDto> statsForAthlete(@PathVariable("id") Long athleteId) {
        Athlete athlete = athleteService.findById(athleteId);
        List<Training> trainings = trainingService.findByAthleteId(athleteId);

        AthleteStatsDto dto = buildStats(athlete, trainings);
        return ResponseEntity.ok(dto);
    }

    // Método privado que calcula las estadísticas
    private AthleteStatsDto buildStats(Athlete athlete, List<Training> trainings) {
        AthleteStatsDto dto = new AthleteStatsDto();

        dto.setAthleteId(athlete.getId());
        dto.setNombre(athlete.getNombre());
        dto.setDisciplina(athlete.getDisciplina());

        long total = trainings.size();
        dto.setTotalEntrenamientos(total);

        if (total == 0) {
            dto.setPromedioValor(0.0);
            dto.setMejorMarca(0.0);
            dto.setPeorMarca(0.0);
            dto.setTotalNacionales(0);
            dto.setTotalInternacionales(0);
            dto.setPromedioNacionales(0.0);
            dto.setPromedioInternacionales(0.0);
            return dto;
        }

        double sum = 0.0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;

        long totalNac = 0;
        long totalInt = 0;
        double sumNac = 0.0;
        double sumInt = 0.0;

        for (Training t : trainings) {
            double v = (t.getValor() != null) ? t.getValor() : 0.0;
            sum += v;
            if (v > max) max = v;
            if (v < min) min = v;

            if ("internacional".equalsIgnoreCase(t.getUbicacion())) {
                totalInt++;
                sumInt += v;
            } else { // por defecto lo tratamos como nacional
                totalNac++;
                sumNac += v;
            }
        }

        dto.setPromedioValor(sum / total);
        dto.setMejorMarca(max);
        dto.setPeorMarca(min);

        dto.setTotalNacionales(totalNac);
        dto.setTotalInternacionales(totalInt);

        dto.setPromedioNacionales(totalNac > 0 ? (sumNac / totalNac) : 0.0);
        dto.setPromedioInternacionales(totalInt > 0 ? (sumInt / totalInt) : 0.0);

        return dto;
    }
}
