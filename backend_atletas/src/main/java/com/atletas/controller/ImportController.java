package com.atletas.controller;

import com.atletas.service.ImportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final ImportService importService;

    public ImportController(ImportService importService) {
        this.importService = importService;
    }

    // IMPORTAR ATLETAS DESDE JSON
    // POST /api/import/json
    @PostMapping("/json")
    public ResponseEntity<String> importAthletesFromJson() {
        try {
            int count = importService.importAthletesFromJson();
            String message = "Se importaron " + count + " atletas desde exports/atletas.json";
            return ResponseEntity.ok(message);
        } catch (IOException e) {
            String message = "No se pudo importar atletas: " + e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(message);
        }
    }
}
