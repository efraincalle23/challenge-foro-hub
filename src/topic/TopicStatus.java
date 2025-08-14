// src/main/java/com/aluracursos/forohub/domain/topic/TopicStatus.java
package com.aluracursos.forohub.domain.topic;

// Enum para representar el estado de un tópico.
public enum TopicStatus {
    OPEN,
    CLOSED,
    ANSWERED
}

// src/main/java/com/aluracursos/forohub/domain/topic/Topic.java
package com.aluracursos.forohub.domain.topic;

import jakarta.persistence.*;
        import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

// Entidad JPA para la tabla 'topics'
@Table(name = "topics")
@Entity(name = "Topic")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String message;
    @Column(name = "creation_date")
    private LocalDateTime creationDate;
    @Enumerated(EnumType.STRING)
    private TopicStatus status;
    private String author;
    private String course;

    public Topic(TopicDto topicDto) {
        this.title = topicDto.title();
        this.message = topicDto.message();
        this.creationDate = LocalDateTime.now();
        this.status = TopicStatus.OPEN;
        this.author = topicDto.author();
        this.course = topicDto.course();
    }

    public void updateData(TopicUpdateDto updateDto) {
        if (updateDto.title() != null) {
            this.title = updateDto.title();
        }
        if (updateDto.message() != null) {
            this.message = updateDto.message();
        }
        if (updateDto.status() != null) {
            this.status = updateDto.status();
        }
        if (updateDto.author() != null) {
            this.author = updateDto.author();
        }
        if (updateDto.course() != null) {
            this.course = updateDto.course();
        }
    }
}

// src/main/java/com/aluracursos/forohub/domain/topic/TopicRepository.java
package com.aluracursos.forohub.domain.topic;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repositorio para la entidad Topic, usa JpaRepository
public interface TopicRepository extends JpaRepository<Topic, Long> {
    // Método para verificar si ya existe un tópico con el mismo título y mensaje
    boolean existsByTitleAndMessage(String title, String message);

    Optional<Topic> findByTitleAndMessage(String title, String message);
}

// src/main/java/com/aluracursos/forohub/domain/topic/TopicDto.java
package com.aluracursos.forohub.domain.topic;

import jakarta.validation.constraints.NotBlank;

// DTO para la creación de un nuevo tópico.
// @NotBlank valida que los campos no sean nulos ni vacíos.
public record TopicDto(
        @NotBlank
        String title,
        @NotBlank
        String message,
        @NotBlank
        String author,
        @NotBlank
        String course
) {}

// src/main/java/com/aluracursos/forohub/domain/topic/TopicDetailsDto.java
package com.aluracursos.forohub.domain.topic;

import java.time.LocalDateTime;

// DTO para mostrar los detalles de un tópico
public record TopicDetailsDto(
        Long id,
        String title,
        String message,
        LocalDateTime creationDate,
        TopicStatus status,
        String author,
        String course
) {
    public TopicDetailsDto(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreationDate(),
                topic.getStatus(),
                topic.getAuthor(),
                topic.getCourse()
        );
    }
}

// src/main/java/com/aluracursos/forohub/domain/topic/TopicUpdateDto.java
package com.aluracursos.forohub.domain.topic;

import jakarta.validation.constraints.NotNull;

// DTO para la actualización de un tópico.
public record TopicUpdateDto(
        @NotNull
        Long id,
        String title,
        String message,
        TopicStatus status,
        String author,
        String course
) {}
