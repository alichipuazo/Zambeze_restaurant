package com.example.restaurantfx;

public class TestMain {
    public static void main(String[] args) {
        ZambezeRestaurant restaurant = new ZambezeRestaurant();

        Food lasagna = new Food("lasagna", 8.00, false);
        Beverages juice = new Beverages("Juice", 2.50, "Medium");

        restaurant.addMenuItem(lasagna);
        restaurant.addMenuItem(juice);

        System.out.println(restaurant.getMenu().size());

        Order order = restaurant.createOrder();
        try {
            order.addItem(lasagna);
            System.out.println(order.getTotal());
            order.pay();
            order.addItem(juice);
        } catch (InvalidOrder e) {
            System.out.println("Error: " + e.getMessage());
        }
        ReceiptManager manager = new ReceiptManager();
        try {
            manager.saveReceipt(order, "receipts.txt");
            for (String line : manager.loadReceipts("receipts.txt")){
                System.out.println(line);
            }
        } catch (java.io.IOException e){
            System.out.println("File error: " + e.getMessage());
        }
    }
}
