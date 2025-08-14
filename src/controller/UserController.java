// src/main/java/com/aluracursos/forohub/controller/UserController.java
package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.user.User;
import com.aluracursos.forohub.domain.user.UserRepository;
import com.aluracursos.forohub.domain.user.UserRegistrationDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;

@RestController
@RequestMapping("/register")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<String> registerUser(@RequestBody @Valid UserRegistrationDto registrationDto, UriComponentsBuilder uriBuilder) {
        if (userRepository.findByLogin(registrationDto.login()) != null) {
            return ResponseEntity.badRequest().body("El usuario ya existe");
        }

        // Encriptar la contraseña antes de guardarla
        String encryptedPassword = passwordEncoder.encode(registrationDto.password());

        // Crear y guardar el nuevo usuario
        User newUser = new User(null, registrationDto.login(), encryptedPassword);
        userRepository.save(newUser);

        URI url = uriBuilder.path("/register/{id}").buildAndExpand(newUser.getId()).toUri();
        return ResponseEntity.created(url).body("Usuario registrado exitosamente");
    }
}