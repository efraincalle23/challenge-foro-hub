// src/main/java/com/aluracursos/forohub/domain/topic/TopicRepository.java
package com.aluracursos.forohub.domain.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repositorio para la entidad Topic, usa JpaRepository
public interface TopicRepository extends JpaRepository<Topic, Long> {
    // Método para verificar si ya existe un tópico con el mismo título y mensaje
    boolean existsByTitleAndMessage(String title, String message);

    Optional<Topic> findByTitleAndMessage(String title, String message);

    // Nuevo método para encontrar tópicos por autor
    Page<Topic> findByAuthor(String author, Pageable pageable);

    // Nuevo método para encontrar tópicos por curso
    Page<Topic> findByCourse(String course, Pageable pageable);
}
