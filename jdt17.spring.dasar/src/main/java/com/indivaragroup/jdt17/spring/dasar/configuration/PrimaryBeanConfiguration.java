package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.configuration.dto.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

public class PrimaryBeanConfiguration {
    @Primary
    @Bean
    public WorldDTO world1() {
        return new WorldDTO();
    }

    @Bean
    public WorldDTO world2() {
        return new WorldDTO();
    }
}
