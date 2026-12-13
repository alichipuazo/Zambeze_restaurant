package com.example.restaurantfx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RestaurantApp extends Application {
    private ZambezeRestaurant restaurant = new ZambezeRestaurant();
    private Order currentOrder;
    private ReceiptManager receiptManager = new ReceiptManager();
    private ExecutorService kitchenPool = Executors.newFixedThreadPool(2);
    private int orderCounter = 1;

    @Override
    public void start (Stage stage) {
        restaurant.addMenuItem(new Food("Lasagna", 8.00, false));
        restaurant.addMenuItem(new Food("Salad", 6.00, true));
        restaurant.addMenuItem(new Beverages("Coca-Cola", 2.50, "Large "));
        currentOrder = restaurant.createOrder();

        ListView<MenuItem> menuList = new ListView<>();
        menuList.getItems().addAll(restaurant.getMenu());
        ListView<MenuItem> orderList = new ListView<>();
        menuList.setPrefHeight(250);
        orderList.setPrefHeight(250);
        Label totalLabel = new Label("Total : 0.0");
        Label statusLabel = new Label("Welcome!");

        Button addButton = new Button("Add to order");
        Button payButton = new Button("Pay");
        Button kitchenButton = new Button("Send to kitchen");
        Button receiptButton = new Button("Save receipt");
        Button newOrderButton = new Button("New order");

        addButton.setOnAction(e -> {
            MenuItem selected = menuList.getSelectionModel().getSelectedItem();
            try {
                currentOrder.addItem(selected);
                orderList.getItems().add(selected);
                totalLabel.setText("Total: " + currentOrder.getTotal());
            } catch (InvalidOrder ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        } );

        payButton.setOnAction(e -> {
            currentOrder.pay();
            statusLabel.setText("Order has been paid");
            totalLabel.setText("Total: " + currentOrder.getTotal() + "(PAID)");
        } );

        kitchenButton.setOnAction(e -> {
            Kitchen kitchen = new Kitchen(currentOrder, orderCounter++,
                    msg -> Platform.runLater(()->statusLabel.setText(msg)));
            kitchenPool.submit(kitchen);
        } );

        receiptButton.setOnAction(e ->{
            try{
                receiptManager.saveReceipt(currentOrder, "receipts.txt");
                statusLabel.setText("Receipt was saved");
            } catch (IOException ex) {
                new Alert(Alert.AlertType.ERROR, "File error: " + ex.getMessage()).showAndWait();
            }
        } );

        newOrderButton.setOnAction(e -> {
            currentOrder = restaurant.createOrder();
            orderList.getItems().clear();
            totalLabel.setText("Total: 0.0");
            statusLabel.setText("New order started");
        } );
        HBox buttons = new HBox(10,payButton,kitchenButton,receiptButton,newOrderButton);
        VBox menuBox = new VBox(10, new Label("Menu"), menuList, addButton);
        VBox orderBox = new VBox(10, new Label("Your Order"), orderList, totalLabel, statusLabel, buttons);
        HBox lists = new HBox(20,menuBox, orderBox);
        VBox root = new VBox(10, lists);
        root.setPadding(new Insets(15));

        stage.setTitle("ZambezeRestaurant");
        stage.setScene(new Scene(root,800, 450));
        stage.show();
    }
    @Override
    public void stop() {
        kitchenPool.shutdownNow();
    }
    public static void main(String[] args) {
        launch();
    }
}
