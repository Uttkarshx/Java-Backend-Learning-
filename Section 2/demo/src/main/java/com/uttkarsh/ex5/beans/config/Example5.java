package com.uttkarsh.ex5.beans.config;
import com.uttkarsh.ex5.beans.Coffee;
import com.uttkarsh.ex5.beans.CoffeeShop;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Example5{
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(projectConfig.class);
        var coffeeShop = context.getBean(CoffeeShop.class);
        Coffee coffee = context.getBean(Coffee.class);
        System.out.println(coffee.makeCoffee()); 
        
    }
}
