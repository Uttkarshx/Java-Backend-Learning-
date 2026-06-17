package com.uttkarsh.ex2.beans;

import com.uttkarsh.ex2.beans.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example_2 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var ferrari = context.getBean("ferrari vehicle", Vehicle.class);
        System.out.println("Vehicle value from spring context is : " + ferrari.getName());

        var audi = context.getBean("audi vehicle", Vehicle.class);
        System.out.println("Vehicle value from spring context is : " + audi.getName());

        var helloWorld = context.getBean(String.class);
        System.out.println("String value from spring context is : " + helloWorld);
    }
}
