package com.techstore.spring.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techstore.spring.DTO.usuarioDTO;
import com.techstore.spring.services.authService;

@RestController
@RequestMapping("/api/auth")
public class authController {

    private final authService service;

    public authController(authService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody usuarioDTO usuario) {
        try {
            usuarioDTO nuevoUsuario = service.registrar(usuario);

            nuevoUsuario.setPassword_hash(null); // No devolver la contraseña en la respuesta

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "message", "Usuario registrado exitosamente",
                "data", nuevoUsuario
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "message", e.getMessage()
            ));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody usuarioDTO credenciales) {
        try {
            usuarioDTO usuario = service.login(credenciales.getUsername(), credenciales.getPassword_hash());
            
            usuario.setPassword_hash(null);

            return ResponseEntity.ok(Map.of( 
                "success", true,
                "message", "Login exitoso",
                "data", usuario
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "success", false,
                "message", e.getMessage()
            ));
        }
    }
}
