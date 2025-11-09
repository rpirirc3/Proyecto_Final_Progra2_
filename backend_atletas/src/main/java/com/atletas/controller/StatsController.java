package com.atletas.controller;

import com.atletas.model.Training;
import com.atletas.repository.TrainingRepository;
import org.springframework.web.bind.annotation.*;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
public class StatsController {
    private final TrainingRepository repo;
    public StatsController(TrainingRepository r){this.repo=r;}

    @GetMapping("/historial/{athleteId}")
    public List<Training> historial(@PathVariable Long athleteId){
        return repo.findAll().stream()
                .filter(t -> t.getAthlete()!=null && t.getAthlete().getId().equals(athleteId))
                .sorted(Comparator.comparing(Training::getFecha))
                .toList();
    }

    @GetMapping("/resumen/{athleteId}")
    public Map<String,Object> resumen(@PathVariable Long athleteId){
        List<Training> list = repo.findAll().stream()
                .filter(t -> t.getAthlete()!=null && t.getAthlete().getId().equals(athleteId)).toList();
        DoubleSummaryStatistics stats = list.stream()
                .map(Training::getValor).filter(v->v!=null).mapToDouble(Double::doubleValue).summaryStatistics();
        double mejor = list.stream().map(Training::getValor).filter(v->v!=null).min(Double::compare).orElse(0.0);
        long nac = list.stream().filter(t->"nacional".equalsIgnoreCase(t.getUbicacion())).count();
        long inter = list.stream().filter(t->"internacional".equalsIgnoreCase(t.getUbicacion())).count();
        return Map.of("promedio", stats.getAverage(), "mejorMarca", mejor, "nacional", nac, "internacional", inter);
    }
}