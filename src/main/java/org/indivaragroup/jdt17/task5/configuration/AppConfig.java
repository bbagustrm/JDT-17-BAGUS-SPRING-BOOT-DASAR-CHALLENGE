package org.indivaragroup.jdt17.task5.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String applicationName(){
        return "Spring Basic Training JDT 17";
    }
}
