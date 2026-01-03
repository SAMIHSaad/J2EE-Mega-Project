package ma.emsi.samih.billingservice.mcp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;

@Configuration
public class McpConfig {

    @Bean
    @Description("Returns a simple greeting from Billing Service")
    public Function<String, String> greetBilling() {
        return request -> "Hello " + request + " from Billing Service";
    }
}
