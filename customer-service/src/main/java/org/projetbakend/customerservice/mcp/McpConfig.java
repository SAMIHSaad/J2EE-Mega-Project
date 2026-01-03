package org.projetbakend.customerservice.mcp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;

@Configuration
public class McpConfig {

    @Bean
    @Description("Returns a simple greeting from Customer Service")
    public Function<String, String> greetCustomer() {
        return request -> "Hello " + request + " from Customer Service";
    }
}
