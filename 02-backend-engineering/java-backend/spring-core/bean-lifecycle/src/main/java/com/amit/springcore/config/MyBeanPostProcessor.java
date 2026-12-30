package com.amit.springcore.config;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import com.amit.springcore.service.LifecycleDemoService;

@Component 
public class MyBeanPostProcessor implements  BeanPostProcessor{
    
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        if(bean instanceof LifecycleDemoService) {
            System.out.println("Before Initialization : " + beanName);
        }

        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if(bean instanceof LifecycleDemoService) {
            System.out.println("After Initialization : " + beanName);
        }

        return bean;
    }

}
