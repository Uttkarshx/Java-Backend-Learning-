package com.uttkarshx.demo.config;

import com.uttkarshx.demo.beans.Vechile;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {
    @Bean
    Vechile vechile() {
        var veh = new Vechile();
        veh.setName("Tesla");
        return veh;
    }

    @Bean
    String hello() {
        return "Hello World!";
    }

    @Bean
    Integer luckyNumber() {
        return 16;
    }
}

