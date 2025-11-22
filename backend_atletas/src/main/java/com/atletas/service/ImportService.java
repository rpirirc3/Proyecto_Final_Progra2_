package com.atletas.service;

import com.atletas.model.Athlete;
import com.atletas.repository.AthleteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

@Service
public class ImportService {

    private final AthleteRepository athleteRepository;
    private final ObjectMapper objectMapper;

    // Carpeta donde se guardan los exports (por defecto "exports")
    @Value("${app.exports.dir:exports}")
    private String exportsDir;

    public ImportService(AthleteRepository athleteRepository) {
        this.athleteRepository = athleteRepository;

        // Configuramos el ObjectMapper para manejar LocalDate, etc.
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    /**
     * Lee el archivo exports/atletas.json y guarda los atletas en la BD.
     *
     * @return cantidad de atletas importados
     * @throws IOException si el archivo no existe o hay error de lectura
     */
    public int importAthletesFromJson() throws IOException {

        // Mismo nombre y carpeta que usa el export
        Path filePath = Paths.get(exportsDir, "atletas.json");

        if (!Files.exists(filePath)) {
            throw new IOException("No se encontro el archivo: " + filePath.toAbsolutePath());
        }

        try (InputStream in = Files.newInputStream(filePath)) {
            Athlete[] athletesArray = objectMapper.readValue(in, Athlete[].class);
            List<Athlete> athletes = Arrays.asList(athletesArray);

            // saveAll inserta o actualiza según el id
            athleteRepository.saveAll(athletes);

            return athletes.size();
        }
    }
}
