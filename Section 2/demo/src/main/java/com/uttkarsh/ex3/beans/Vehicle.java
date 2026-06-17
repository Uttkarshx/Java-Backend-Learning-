package com.uttkarsh.ex3.beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
    private String name ;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void sayHello(){
        System.out.println("Hello World from component Vehicle bean ");

    }
    @PostConstruct
    public void Initialize(){
        this.name = "AUdi";

    }

    @PreDestroy
    public void Destroy(){
        System.out.println("Vehicle Destroyed from component Vehicle bean ");
    }


}
