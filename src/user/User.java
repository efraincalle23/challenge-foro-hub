// src/main/java/com/aluracursos/forohub/domain/user/User.java
package com.aluracursos.forohub.domain.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

// Entidad JPA para la tabla 'users'
@Table(name = "users")
@Entity(name = "User")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String login;
    private String password;

    // Implementación de UserDetails de Spring Security
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(); // Por simplicidad, no estamos usando roles
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

// src/main/java/com/aluracursos/forohub/domain/user/UserRepository.java
package com.aluracursos.forohub.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

// Repositorio para la entidad User, con método para buscar por login
public interface UserRepository extends JpaRepository<User, Long> {
    UserDetails findByLogin(String login);
}

// src/main/java/com/aluracursos/forohub/domain/user/AuthenticationDto.java
package com.aluracursos.forohub.domain.user;

import jakarta.validation.constraints.NotBlank;

// DTO para recibir las credenciales de autenticación
public record AuthenticationDto(
        @NotBlank
        String login,
        @NotBlank
        String password
) {}

// src/main/java/com/aluracursos/forohub/domain/user/LoginResponseDto.java
package com.aluracursos.forohub.domain.user;

// DTO para la respuesta del login
public record LoginResponseDto(String token) {}
