package com.uttkarsh.ex1.beans;

import com.uttkarsh.ex1.beans.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example_1
{
  public static void main(String[] args) {
      var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
      var veh = context.getBean("vehicle1", Vehicle.class);
      System.out.println("Vehicle value from spring context is : " + veh.getName());

      var vehicle = (Vehicle) context.getBean("vehicle2");
      System.out.println("Vehicle value from spring context is : " + vehicle.getName());
  }
}
