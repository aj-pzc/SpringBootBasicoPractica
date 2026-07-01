package com.ebac.modulo39.ByAnnotations.config;

import com.ebac.modulo39.ByAnnotations.service.DataBase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class Config {
        @Bean
        public DataBase claseBean(){
            return new DataBase();
        }
}
