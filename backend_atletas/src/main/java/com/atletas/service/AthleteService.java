package com.atletas.service;

import com.atletas.model.Athlete;
import com.atletas.repository.AthleteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AthleteService {

    private final AthleteRepository repo;

    public AthleteService(AthleteRepository repo) {
        this.repo = repo;
    }

    // 🔹 usado por varios controladores para listar todos los atletas
    public List<Athlete> list() {
        return repo.findAll();
    }

    // (si prefieres este nombre, también lo puedes usar en otros servicios)
    public List<Athlete> findAll() {
        return repo.findAll();
    }

    public Athlete findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Athlete save(Athlete athlete) {
        return repo.save(athlete);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
