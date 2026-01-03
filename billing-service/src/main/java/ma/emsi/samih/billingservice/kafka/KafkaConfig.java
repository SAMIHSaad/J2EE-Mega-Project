package ma.emsi.samih.billingservice.kafka;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class KafkaConfig {

    @Bean
    public Consumer<String> billingConsumer() {
        return message -> System.out.println("Billing Service received: " + message);
    }
}
