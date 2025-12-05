package com.spring.core.AnnotationBasedConfigurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.spring.core.AnnotationBasedConfigurations")
public class AppConfig {

//    @Bean
//    public Vehicle Car(){
//        return new Car();
//    }
//
//    @Bean
//    public Vehicle Bike(){
//        return  new Bike();
//    }
//
//    @Bean
//    public Vehicle Cycle(){
//        return new Cycle();
//    }
//
//    @Bean
//    public Traveller traveller(){
//        return new Traveller(Car());
//    }

}
