// src/main/java/com/aluracursos/forohub/controller/TopicController.java
package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.topic.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

// Controlador REST para manejar los tópicos
@RestController
@RequestMapping("/topicos")
public class TopicController {
    @Autowired
    private TopicRepository topicRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicDetailsDto> createTopic(@RequestBody @Valid TopicDto topicDto, UriComponentsBuilder uriBuilder) {
        // Validación de reglas de negocio: no permitir tópicos duplicados
        Optional<Topic> existingTopic = topicRepository.findByTitleAndMessage(topicDto.title(), topicDto.message());
        if (existingTopic.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        Topic topic = topicRepository.save(new Topic(topicDto));
        URI url = uriBuilder.path("/topicos/{id}").buildAndExpand(topic.getId()).toUri();
        return ResponseEntity.created(url).body(new TopicDetailsDto(topic));
    }

    @GetMapping
    public ResponseEntity<Page<TopicDetailsDto>> listAllTopics(@PageableDefault(size = 10, sort = "creationDate", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Topic> topics = topicRepository.findAll(pageable);
        return ResponseEntity.ok(topics.map(TopicDetailsDto::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicDetailsDto> getTopicById(@PathVariable Long id) {
        Topic topic = topicRepository.findById(id).orElse(null);
        if (topic == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new TopicDetailsDto(topic));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicDetailsDto> updateTopic(@PathVariable Long id, @RequestBody @Valid TopicUpdateDto updateDto) {
        // Verificar si el tópico existe antes de actualizar
        Optional<Topic> optionalTopic = topicRepository.findById(id);
        if (optionalTopic.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Topic topic = optionalTopic.get();
        // Aplicar la lógica de negocio para no duplicar tópicos
        if (updateDto.title() != null && updateDto.message() != null) {
            Optional<Topic> existingTopic = topicRepository.findByTitleAndMessage(updateDto.title(), updateDto.message());
            if (existingTopic.isPresent() && !existingTopic.get().getId().equals(topic.getId())) {
                return ResponseEntity.badRequest().build();
            }
        }

        topic.updateData(updateDto);
        topicRepository.save(topic); // El save se realiza automáticamente por la transacción
        return ResponseEntity.ok(new TopicDetailsDto(topic));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> deleteTopic(@PathVariable Long id) {
        // Verificar si el tópico existe antes de eliminar
        if (topicRepository.existsById(id)) {
            topicRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}