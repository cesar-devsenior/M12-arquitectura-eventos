package com.devsenior.cdiaz.eventos.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificacionListener {
    private static final Logger log = LoggerFactory.getLogger(NotificacionListener.class);

    // Escucha el tópico y se asigna a un Consumer Group
    @KafkaListener(topics = "topic-notificaciones", groupId = "grupo-notificaciones-1")
    public void consumirMensaje(String mensaje) {
        log.info("✅ Evento consumido exitosamente desde Kafka: {}", mensaje);

        // Aquí iría tu lógica de negocio (ej. enviar un email, guardar en BD, etc.)
    }
}
