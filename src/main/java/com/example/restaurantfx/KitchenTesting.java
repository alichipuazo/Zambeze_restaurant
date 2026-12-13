package com.example.restaurantfx;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class KitchenTesting {
    public static void main(String[] args) throws InvalidOrder {
        ZambezeRestaurant restaurant = new ZambezeRestaurant();
        Order order1 = restaurant.createOrder();
        order1.addItem(new Food("Lasagna", 7.00, false));
        order1.addItem(new Food("Salad", 5.00,true));
        Order order2 = restaurant.createOrder();
        order2.addItem(new Beverages("Juice", 2.39,"Medium"));

        ExecutorService pool= Executors.newFixedThreadPool(2);
        pool.submit(new Kitchen(order1, 1));
        pool.submit(new Kitchen(order2, 2));
        pool.shutdown();
    }
}
