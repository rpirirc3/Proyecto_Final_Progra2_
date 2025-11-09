package com.atletas.util;

import com.atletas.model.Athlete;
import com.atletas.model.Training;
import com.atletas.repository.AthleteRepository;
import com.atletas.repository.TrainingRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class ExportService {
    private final AthleteRepository athleteRepo;
    private final TrainingRepository trainingRepo;
    private final ObjectMapper mapper;

    public ExportService(AthleteRepository athleteRepo,
                         TrainingRepository trainingRepo,
                         ObjectMapper mapper) {
        this.athleteRepo = athleteRepo;
        this.trainingRepo = trainingRepo;
        this.mapper = mapper;
    }

    public Path exportAtletasJson(Path dir) throws Exception {
        List<Athlete> list = athleteRepo.findAll();
        Files.createDirectories(dir);
        Path out = dir.resolve("atletas.json");
        try (Writer w = Files.newBufferedWriter(out)) {
            mapper.writerWithDefaultPrettyPrinter().writeValue(w, list);
        }
        return out;
    }

    public Path exportEntrenamientosCsv(Path dir) throws Exception {
        List<Training> list = trainingRepo.findAll();
        Files.createDirectories(dir);
        Path out = dir.resolve("entrenamientos.csv");
        try (Writer w = Files.newBufferedWriter(out);
             CSVPrinter csv = new CSVPrinter(
                     w, CSVFormat.DEFAULT.withHeader(
                             "id", "fecha", "tipo", "valor", "ubicacion", "pais", "athlete_id"))) {
            for (Training t : list) {
                csv.printRecord(
                        t.getId(),
                        t.getFecha(),
                        t.getTipo(),
                        t.getValor(),
                        t.getUbicacion(),
                        t.getPais(),
                        (t.getAthlete() != null ? t.getAthlete().getId() : null)
                );
            }
        }
        return out;
    }
}