package com.duoc.consumidorauditoria.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_HORARIOS = "cola-horarios";

    @Bean
    public Queue horariosQueue() {
        return new Queue(QUEUE_HORARIOS, true);
    }
}