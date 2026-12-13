package com.example.restaurantfx;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class Kitchen implements Runnable{
    private static final AtomicInteger completed = new AtomicInteger(0);
    private Order order;
    private int orderNumber;
    private Consumer<String> listener;

    public Kitchen(Order order, int orderNumber) {
        this(order, orderNumber, System.out::println);
    }

    public Kitchen(Order order, int orderNumber, Consumer<String> listener) {
        this.order = order;
        this.orderNumber = orderNumber;
        this.listener = listener;
    }

    @Override
    public void run() {
        listener.accept("Order "+ orderNumber +": started");
        for (MenuItem item : order.getItems()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
            listener.accept("Order " + ": prepared " + item.getName());
        }
        int count = completed.incrementAndGet();
        listener.accept("Order " + orderNumber + " is ready Total orders done: " + count);
    }
}
