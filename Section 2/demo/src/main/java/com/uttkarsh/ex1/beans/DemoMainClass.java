package com.uttkarsh.ex1.beans;


import com.uttkarsh.ex1.beans.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.setName("Audi");
        System.out.println("Vehicle name from non spring context is : " + vehicle.getName());

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var veh = context.getBean("vehicle1", Vehicle.class);
        System.out.println("Vehicle name from spring context is : " + veh.getName());
        String hello = context.getBean(String.class);
        System.out.println("String value from spring context is : " + hello);
        Integer num = context.getBean(Integer.class);
        System.out.println("Integer value from spring context is : " + num);
    }
}
