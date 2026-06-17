package com.uttkarsh.ex4.beans;

import com.uttkarsh.ex4.beans.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example_4 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var person = context.getBean(Person.class);
        var vehicle = context.getBean(Vehicle.class);
        System.out.println("Person: " + person.getName());
        System.out.println("Vehicle: " + vehicle.getName());
        System.out.println("Vehiclle that person  own is "+ person.getVehicle());



        var car= context.getBean(Car.class);
        var engine = context.getBean(Engine.class);
        System.out.println("Car: " + car.getName());
        System.out.println("Engine: " + engine.getName());
        System.out.println("Engine  that car own is "+ car.getEngine());
    }
}
