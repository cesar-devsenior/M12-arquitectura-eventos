package com.devsenior.cdiaz.eventos.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificacionController {
    
    private static final Logger log = LoggerFactory.getLogger(NotificacionController.class);
    private static final String TOPIC = "topic-notificaciones";

    private final KafkaTemplate<String, String> kafkaTemplate;

    // Inyección de dependencias por constructor
    public NotificacionController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<String> enviarNotificacion(@RequestBody String mensaje) {
        log.info("📡 Produciendo evento hacia Kafka: {}", mensaje);

        // Disparar y olvidar (Fire and forget)
        kafkaTemplate.send(TOPIC, mensaje);

        return ResponseEntity.ok("Evento publicado en el broker con éxito: " + mensaje);
    }
}
