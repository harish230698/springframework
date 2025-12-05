package com.spring.core.AnnotationBasedConfigurations;

import org.springframework.stereotype.Component;

@Component("cycle")
public class Cycle implements Vehicle {
    @Override
    public void move() {

    }
}
