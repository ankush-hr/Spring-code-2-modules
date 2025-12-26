package com.codingankush.modules2intro.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MaperConfig {
    @Bean
    public ModelMapper getModleMapper(){
        return new ModelMapper();
    }

}