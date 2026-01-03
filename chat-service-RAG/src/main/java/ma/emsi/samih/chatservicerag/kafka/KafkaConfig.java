package ma.emsi.samih.chatservicerag.kafka;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class KafkaConfig {

    @Bean
    public Consumer<String> chatConsumer() {
        return message -> System.out.println("Chat Service received: " + message);
    }
}
