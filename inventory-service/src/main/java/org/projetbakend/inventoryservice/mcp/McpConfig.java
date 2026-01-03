package org.projetbakend.inventoryservice.mcp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;

@Configuration
public class McpConfig {

    @Bean
    @Description("Returns a simple greeting from Inventory Service")
    public Function<String, String> greetInventory() {
        return request -> "Hello " + request + " from Inventory Service";
    }
}
