package com.example.restaurantfx;

import java.util.concurrent.atomic.AtomicInteger;

public class Kitchen implements Runnable{
    private static final AtomicInteger completed = new AtomicInteger(0);
    private Order order;
    private int orderNumber;

    public Kitchen(Order order, int orderNumber) {
        this.order = order;
        this.orderNumber = orderNumber;
    }

    @Override
    public void run() {
        System.out.println("Order " + orderNumber + ": started");
        for (MenuItem item : order.getItems()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("Order " + orderNumber + ": prepared " + item.getName());
        }
        int count = completed.incrementAndGet();
        System.out.println("Order " + orderNumber + " is ready Total orders done: " + count);
    }
}
