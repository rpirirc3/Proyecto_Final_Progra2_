package com.atletas.controller;

import com.atletas.model.Athlete;
import com.atletas.service.AthleteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atletas")
@RequiredArgsConstructor
public class AthleteController {

    private final AthleteService service;

    // GET /api/atletas  -> lista todos los atletas
    @GetMapping
    public ResponseEntity<List<Athlete>> list() {
        List<Athlete> atletas = service.findAll();
        return ResponseEntity.ok(atletas);
    }

    // GET /api/atletas/{id}  -> obtiene un atleta por id
    @GetMapping("/{id}")
    public ResponseEntity<Athlete> get(@PathVariable("id") Long id) {
        Athlete athlete = service.findById(id);
        return ResponseEntity.ok(athlete);
    }

    // POST /api/atletas  -> crea un atleta
    @PostMapping
    public ResponseEntity<Athlete> create(@RequestBody Athlete a) {
        Athlete saved = service.save(a);
        return ResponseEntity.ok(saved);
    }

    // PUT /api/atletas/{id}  -> actualiza un atleta
    @PutMapping("/{id}")
    public ResponseEntity<Athlete> update(@PathVariable("id") Long id,
                                          @RequestBody Athlete a) {
        a.setId(id);
        Athlete updated = service.save(a);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/atletas/{id}  -> elimina un atleta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
