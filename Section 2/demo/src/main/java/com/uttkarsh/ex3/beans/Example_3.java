package com.uttkarsh.ex3.beans;

import com.uttkarsh.ex3.beans.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example_3 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var veh = context.getBean(Vehicle.class);
        System.out.println("Vehicle name from Spring Context is " + veh.getName());
        veh.sayHello();
        context.close();
    }
}
