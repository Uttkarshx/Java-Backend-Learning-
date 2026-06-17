package com.uttkarsh.ex2.beans.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnotherConfig {
    @Bean
    String helloWorld() {
        return "hello world";
    }
}
