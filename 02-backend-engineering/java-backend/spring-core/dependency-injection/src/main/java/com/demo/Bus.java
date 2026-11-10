package com.demo;

public class Bus implements Vehicle {

    Discount discount;
    private String brandName;
    private double maximumRetailPrice;

    Bus() {}

    Bus(Discount discount) {
        this.discount = discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    @Override
    public String mileage() {
        return "Mileage of Bus is 10 km/l";
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    @Override
    public String getBrandName() {
        return brandName;
    }

    @Override
    public String getDiscount() {
        return discount.getDiscount();
    }

    public double getMaximumRetailPrice() {
        return maximumRetailPrice;
    }

    public void setMaximumRetailPrice(double maximumRetailPrice) {
        this.maximumRetailPrice = maximumRetailPrice;
    }
    
}
