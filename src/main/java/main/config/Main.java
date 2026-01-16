package main.config;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.io.IOException;

@SpringBootApplication
@ComponentScan(basePackages = {"main.messaging", "main.config", "main.controller", "main.model", "main.repository", "main.service"})
@EnableJpaRepositories("main.repository")
@EntityScan("main.model")
@EnableScheduling
public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) throws IOException {
        LOGGER.info("Starting application");
        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

        LOGGER.info("Application started");

    }
}
