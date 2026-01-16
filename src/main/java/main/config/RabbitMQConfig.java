package main.config;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String EXCHANGE = "shelter.animal.events";

    @Bean
    public FanoutExchange shelterExchange() {
        return new FanoutExchange(EXCHANGE);
    }
}
