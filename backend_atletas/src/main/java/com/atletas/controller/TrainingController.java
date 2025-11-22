package com.atletas.controller;

import com.atletas.model.Athlete;
import com.atletas.model.Training;
import com.atletas.service.AthleteService;
import com.atletas.service.TrainingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
public class TrainingController {

    private final TrainingService trainingService;
    private final AthleteService athleteService;

    public TrainingController(TrainingService trainingService,
                              AthleteService athleteService) {
        this.trainingService = trainingService;
        this.athleteService = athleteService;
    }

    // GET /api/entrenamientos -> lista todos los entrenamientos
    @GetMapping
    public ResponseEntity<List<Training>> list() {
        return ResponseEntity.ok(trainingService.findAll());
    }

    // GET /api/entrenamientos/{id} -> obtiene un entrenamiento por id
    @GetMapping("/{id}")
    public ResponseEntity<Training> get(@PathVariable("id") Long id) {
        return ResponseEntity.ok(trainingService.findById(id));
    }

    // POST /api/entrenamientos -> crea un entrenamiento SIN asociar atleta
    @PostMapping
    public ResponseEntity<Training> create(@RequestBody Training training) {
        Training saved = trainingService.save(training);
        return ResponseEntity.ok(saved);
    }

    // ✅ Opción A:
    // POST /api/entrenamientos/atleta/{athleteId}
    // Crea un entrenamiento asociado al atleta indicado
    @PostMapping("/atleta/{athleteId}")
    public ResponseEntity<Training> createForAthlete(
            @PathVariable("athleteId") Long athleteId,
            @RequestBody Training training) {

        Athlete athlete = athleteService.findById(athleteId); // lanza excepción si no existe
        training.setAthlete(athlete);                         // se asocia el atleta
        Training saved = trainingService.save(training);      // se guarda con athlete_id
        return ResponseEntity.ok(saved);
    }

    // PUT /api/entrenamientos/{id} -> actualiza un entrenamiento
    @PutMapping("/{id}")
    public ResponseEntity<Training> update(@PathVariable("id") Long id,
                                           @RequestBody Training training) {
        training.setId(id);
        Training updated = trainingService.save(training);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/entrenamientos/{id} -> elimina un entrenamiento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        trainingService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
