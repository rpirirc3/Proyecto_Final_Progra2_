package com.atletas.controller;

import com.atletas.util.ExportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/export")
public class ExportController {
    private final ExportService exportService;
    public ExportController(ExportService e){this.exportService=e;}

    @GetMapping("/json")
    public ResponseEntity<?> exportJson() throws Exception {
        Path dir = Paths.get("exports");
        dir.toFile().mkdirs();
        var p = exportService.exportAtletasJson(dir);
        return ResponseEntity.ok("JSON generado en: " + p.toAbsolutePath());
    }

    @GetMapping("/csv")
    public ResponseEntity<?> exportCsv() throws Exception {
        Path dir = Paths.get("exports");
        dir.toFile().mkdirs();
        var p = exportService.exportEntrenamientosCsv(dir);
        return ResponseEntity.ok("CSV generado en: " + p.toAbsolutePath());
    }
}