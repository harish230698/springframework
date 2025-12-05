package com.spring.core.AnnotationBasedConfigurations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("traveller")
public class Traveller {

    private Vehicle vehicle;

    public Traveller(@Qualifier("car") Vehicle vehicle){
        this.vehicle=vehicle;
    }

    public void startJourney(){
        this.vehicle.move();
    }
}
