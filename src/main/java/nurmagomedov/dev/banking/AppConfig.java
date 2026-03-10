package nurmagomedov.dev.banking;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "nurmagomedov.dev.banking")
@PropertySource("classpath:application.properties")
public class AppConfig {
}