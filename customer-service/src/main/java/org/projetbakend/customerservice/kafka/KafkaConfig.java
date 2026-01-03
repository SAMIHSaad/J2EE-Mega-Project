package org.projetbakend.customerservice.kafka;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class KafkaConfig {

    @Bean
    public Consumer<String> customerConsumer() {
        return message -> System.out.println("Customer Service received: " + message);
    }
}
