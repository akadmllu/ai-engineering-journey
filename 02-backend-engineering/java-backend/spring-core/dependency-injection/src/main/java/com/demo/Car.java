package com.demo;

public class Car implements Vehicle {

    Discount discount;
    private String brandName;
    private double maximumRetailPrice;

    Car() {
    }

    Car(Discount discount) {
        this.discount = discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    @Override
    public String mileage() {
        return "Mileage of Car is 15 km/l";
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    @Override
    public String getDiscount() {
        return discount.getDiscount();
    }

    @Override
    public String getBrandName() {
        return brandName;
    }

    public double getMaximumRetailPrice() {
        return maximumRetailPrice;
    }

    public void setMaximumRetailPrice(double maximumRetailPrice) {
        this.maximumRetailPrice = maximumRetailPrice;
    }

}
