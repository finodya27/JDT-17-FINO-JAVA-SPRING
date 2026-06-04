package com.indivaragroup.jdt17.spring.dasar.configuration;


import com.indivaragroup.jdt17.spring.dasar.configuration.dto.HelloDTO;
import com.indivaragroup.jdt17.spring.dasar.configuration.dto.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DuplicateBeanConfiguration {

    @Bean
    public HelloDTO hello1() {
        return new HelloDTO();
    }

    @Bean
    public HelloDTO hello2() {
        return new HelloDTO();
    }
}
