package com.atletas.controller;

import com.atletas.dto.AuthRequest;
import com.atletas.dto.AuthResponse;
import com.atletas.model.AppUser;
import com.atletas.repository.AppUserRepository;
import com.atletas.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AppUserRepository repo;
    private final JwtUtil jwt;

    public AuthController(AppUserRepository repo, JwtUtil jwt){ this.repo=repo; this.jwt=jwt; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        AppUser u = repo.findAll().stream()
                .filter(x -> x.getUsername().equals(req.username()) && x.getPassword().equals("{noop}"+req.password()))
                .findFirst().orElse(null);
        if(u==null) return ResponseEntity.status(401).body("Credenciales invalidas");
        String token = jwt.generateToken(u.getUsername(), u.getRole());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}