package com.techstore.spring.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.techstore.spring.DTO.usuarioDTO;
import com.techstore.spring.repository.authRepository;

@Service
public class authService {

    private final authRepository repository;
    private final PasswordEncoder PasswordEncoder;

    public authService(authRepository repository, PasswordEncoder PasswordEncoder) {
        this.repository = repository;
        this.PasswordEncoder = PasswordEncoder;
    }

    public usuarioDTO registrar(usuarioDTO usuario) {
        if (usuario.getUsername() == null || usuario.getUsername().isEmpty()) {
            throw new RuntimeException("El nombre de usuario es obligatorio");
        }

        if (usuario.getPassword_hash() == null || usuario.getPassword_hash().isEmpty()) {
            throw new RuntimeException("La contraseña es obligatoria");
        }

        // Encriptar la contraseña antes de guardarla
        String hashedPassword = PasswordEncoder.encode(usuario.getPassword_hash());
        usuario.setPassword_hash(hashedPassword);

        return repository.registrarUsuario(usuario);
    }

    public usuarioDTO login(String username, String password) {
        usuarioDTO usuario = repository.login(username);

        if (usuario == null || !PasswordEncoder.matches(password, usuario.getPassword_hash())) 
            throw new RuntimeException("Credenciales incorrectas");

        return usuario;
    }

}
