package com.uttkarsh.ex5.beans;

import org.springframework.stereotype.Component;

@Component
public class Cappucino implements Coffee {

    @Override
    public String makeCoffee() {
        return "Cappucino Coffee";
    }

}
