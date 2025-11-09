package com.atletas.controller;

import com.atletas.model.Training;
import com.atletas.service.TrainingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
public class TrainingController {
    private final TrainingService service;
    public TrainingController(TrainingService s){this.service=s;}

    @GetMapping
    public List<Training> list(){ return service.findAll(); }

    @GetMapping("/{id}")
    public Training get(@PathVariable Long id){ return service.findById(id); }

    @PostMapping
    public Training create(@RequestBody Training t){ return service.save(t); }

    @PutMapping("/{id}")
    public Training update(@PathVariable Long id, @RequestBody Training t){
        t.setId(id);
        return service.save(t);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}