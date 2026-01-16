package main.messaging;

import main.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AnimalEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public AnimalEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(String type, Long animalId, String animalName) {
        Map<String, Object> event = new HashMap<>();
        event.put("type", type);
        event.put("animalId", animalId);
        event.put("animalName", animalName);

        // Fanout exchange → routing key ignored
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, "", event);
    }
}
