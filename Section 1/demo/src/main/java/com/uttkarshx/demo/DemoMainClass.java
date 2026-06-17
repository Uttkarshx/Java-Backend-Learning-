package com.uttkarshx.demo;

import com.uttkarshx.demo.beans.Vechile;
import com.uttkarshx.demo.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
    public static void main(String[] args) {
        Vechile vehicle = new Vechile();
        vehicle.setName("Audi");
        System.out.println("Vechile name from non spring context is : " + vehicle.getName());

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var veh = context.getBean(Vechile.class);
        System.out.println("Vechile name from spring context  is  : " + veh.getName());
        String hello = context.getBean(String.class);
        System.out.println("String Value  from spring context  is  : " + hello);
        Integer num = context.getBean(Integer.class);
        System.out.println("Integer Value  from spring context  is  : " + num);
    }
}
