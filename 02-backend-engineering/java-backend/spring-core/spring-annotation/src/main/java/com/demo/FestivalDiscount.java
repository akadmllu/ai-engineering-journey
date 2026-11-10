package com.demo;

import org.springframework.stereotype.Component;

@Component 
public class FestivalDiscount implements Discount {

    @Override
    public String getDiscount() {
        return "Festival Discount is 20%";
    }
    
}
