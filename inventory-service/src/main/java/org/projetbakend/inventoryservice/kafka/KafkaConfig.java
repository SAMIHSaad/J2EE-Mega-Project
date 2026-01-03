package org.projetbakend.inventoryservice.kafka;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class KafkaConfig {

    @Bean
    public Consumer<String> inventoryConsumer() {
        return message -> System.out.println("Inventory Service received: " + message);
    }
}
