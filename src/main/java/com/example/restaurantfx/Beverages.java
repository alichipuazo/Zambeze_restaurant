package com.example.restaurantfx;

public class Beverages extends MenuItem{
    private String size;

    public Beverages(String name, double price, String size) {
        super(name, price);
        this.size = size;

    }

    @Override
    public String getDescription(){
        return size + getName() ;
    }
}