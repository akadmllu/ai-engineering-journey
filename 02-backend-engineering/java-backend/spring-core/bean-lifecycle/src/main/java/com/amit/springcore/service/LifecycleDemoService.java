package com.amit.springcore.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component 
public class LifecycleDemoService {

    private final LifecycleDependency dependency;

    public LifecycleDemoService(LifecycleDependency dependency) {
        this.dependency = dependency;
        System.out.println("LifecycleDemoService Constructor executed.");
    }

    @PostConstruct
    public void init() {
        System.out.println("PostContruct executed.");
        dependency.execute();
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("PreDestory executed.");
    }
}
