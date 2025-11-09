package com.atletas.service;

import com.atletas.model.Training;
import com.atletas.repository.TrainingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainingService {
    private final TrainingRepository repo;
    public TrainingService(TrainingRepository repo){this.repo=repo;}

    public List<Training> findAll(){ return repo.findAll(); }
    public Training findById(Long id){ return repo.findById(id).orElseThrow(); }
    public Training save(Training t){ return repo.save(t); }
    public void delete(Long id){ repo.deleteById(id); }
}