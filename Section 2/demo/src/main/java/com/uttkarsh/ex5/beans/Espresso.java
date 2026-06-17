package com.uttkarsh.ex5.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // Use to resolve Ambuiguity
public class Espresso implements Coffee {
    @Override
    public String makeCoffee() {
        return "Espresso Coffee " ;

    }

}
