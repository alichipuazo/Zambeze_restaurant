package com.example.restaurantfx;

import java.util.ArrayList;


public class Order {
    private ArrayList<MenuItem> items;
    private boolean paid;
    public Order() {
        items = new ArrayList<>();
        paid = false;

    }
    public void addItem(MenuItem item) {
        items.add(item);
    }
    public double getTotal(){
        double total = 0;
        for(MenuItem item : items){
            total = total + item.getPrice();
        }
        return total;
    }
    public boolean isPaid(){
        return paid;
    }
    public void pay(){
        paid = true;
    }
}



