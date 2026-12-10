package com.example.restaurantfx;
import java.util.ArrayList;

public class ZambezeRestaurant {
    private ArrayList<MenuItem> menu;
    private ArrayList<Order> orders;

    public ZambezeRestaurant(){
        menu = new ArrayList<>();
        orders = new ArrayList<>();
    }
    public void addMenuItem(MenuItem item){menu.add(item);}
    public ArrayList<MenuItem> getMenu() {
        return menu;
    }
    public Order createOrder(){
        Order order = new Order();
        orders.add(order);
        return order;
    }
}
