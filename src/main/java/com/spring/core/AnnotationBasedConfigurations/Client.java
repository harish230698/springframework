package com.spring.core.AnnotationBasedConfigurations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Client {

    public static void main(String[] args) {

        //Without Spring IOC - Have create object by our own and manages it.

        Vehicle vehicle = new Bike();

        Traveller traveller = new Traveller(vehicle);
        traveller.startJourney();

        /*
        With SPRING IOC

        Creating Spring IOC Container
        Read the config class - Appconfig.class
        Create and manage the Spring beans

         */

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        //Retrieve Spring Beans from Spring IOC Container
        Car car = applicationContext.getBean(Car.class);
        car.move();

        Bike bike = applicationContext.getBean(Bike.class);
        bike.move();

        Traveller traveller1 = applicationContext.getBean(Traveller.class);
        traveller1.startJourney();
    }
}
