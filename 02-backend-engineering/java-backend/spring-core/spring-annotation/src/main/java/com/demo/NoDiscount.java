package com.demo;

import org.springframework.stereotype.Component;

@Component 
public class NoDiscount implements Discount {

    @Override
    public String getDiscount() {
        return "No Discount";
    }
    
}
