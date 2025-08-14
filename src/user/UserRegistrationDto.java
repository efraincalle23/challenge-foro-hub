// src/main/java/com/aluracursos/forohub/domain/user/UserRegistrationDto.java
package com.aluracursos.forohub.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRegistrationDto(
        @NotBlank
        @Email
        String login,
        @NotBlank
        @Size(min = 6)
        String password
) {}
