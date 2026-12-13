package com.example.restaurantfx;

import java.util.ArrayList;


public class Order implements Payable {
    private ArrayList<MenuItem> items;
    private boolean paid;
    public Order() {
        items = new ArrayList<>();
        paid = false;

    }
    public void addItem(MenuItem item) throws InvalidOrder {
        if (item == null) {
            throw new InvalidOrder("It cannot be empty!");
        }
        if (paid){
            throw new InvalidOrder("You cannot add items to a paid order.");
        }

        items.add(item);
    }
    public double getTotal(){
        double total = 0;
        for(MenuItem item : items){
            total = total + item.getPrice();
        }
        return total;
    }
    @Override
    public boolean isPaid(){

        return paid;
    }
    @Override
    public void pay(){

        paid = true;
    }
    public ArrayList<MenuItem> getItems(){
        return items;
    }
}



