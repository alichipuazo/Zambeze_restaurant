package com.example.restaurantfx;

public class Food extends MenuItem {
    private boolean isGlutenFree;


    public Food(String name, double price, boolean isGlutenFree) {
        super(name, price);
        this.isGlutenFree = isGlutenFree;

    }

    @Override
    public String getDescription() {
        if (isGlutenFree) {
            return getName() + " is gluten free!";
        } else {
            return getName() + " contains gluten!";
        }
    }
}