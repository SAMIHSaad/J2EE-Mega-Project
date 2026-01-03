package ma.emsi.samih.orderservice.mcp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;

@Configuration
public class McpConfig {

    @Bean
    @Description("Returns a simple greeting from Order Service")
    public Function<String, String> greetOrder() {
        return request -> "Hello " + request + " from Order Service";
    }
}
