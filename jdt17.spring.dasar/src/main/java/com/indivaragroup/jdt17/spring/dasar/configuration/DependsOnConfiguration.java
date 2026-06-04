package com.indivaragroup.jdt17.spring.dasar.configuration;


import com.indivaragroup.jdt17.spring.dasar.configuration.dto.HelloDTO;
import com.indivaragroup.jdt17.spring.dasar.configuration.dto.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

@Configuration
public class DependsOnConfiguration {

    @Bean
    @DependsOn(value = {"bar"})
    public HelloDTO foo() {
        return new HelloDTO();
    }

    @Bean
    public WorldDTO bar() {
        return new WorldDTO();
    }
}
