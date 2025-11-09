package com.atletas.controller;

import com.atletas.model.Athlete;
import com.atletas.service.AthleteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atletas")
public class AthleteController {
    private final AthleteService service;

    public AthleteController(AthleteService service){ this.service = service; }

    @GetMapping
    public List<Athlete> list(){ return service.findAll(); }

    @GetMapping("/{id}")
    public Athlete get(@PathVariable Long id){ return service.findById(id); }

    @PostMapping
    public Athlete create(@RequestBody Athlete a){ return service.save(a); }

    @PutMapping("/{id}")
    public Athlete update(@PathVariable Long id, @RequestBody Athlete a){
        a.setId(id);
        return service.save(a);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}