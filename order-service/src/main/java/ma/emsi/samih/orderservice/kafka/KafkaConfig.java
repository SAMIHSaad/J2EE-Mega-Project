package ma.emsi.samih.orderservice.kafka;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class KafkaConfig {

    @Bean
    public Consumer<String> orderConsumer() {
        return message -> System.out.println("Order Service received: " + message);
    }
}
