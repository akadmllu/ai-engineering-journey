package com.amit.springcore.service;

import org.springframework.stereotype.Component;

@Component 
public class LifecycleDependency {
    
    public LifecycleDependency() {
        System.out.println("LifecycleDependency Constructor executed.");
    }

    public void execute() {
        System.out.println("LifecycleDependency is available.");
    }
}
