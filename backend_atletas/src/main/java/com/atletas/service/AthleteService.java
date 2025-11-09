package com.atletas.service;

import com.atletas.model.Athlete;
import com.atletas.repository.AthleteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AthleteService {
    private final AthleteRepository repo;
    public AthleteService(AthleteRepository repo){this.repo=repo;}

    public List<Athlete> findAll(){ return repo.findAll(); }
    public Athlete findById(Long id){ return repo.findById(id).orElseThrow(); }
    public Athlete save(Athlete a){ return repo.save(a); }
    public void delete(Long id){ repo.deleteById(id); }
}