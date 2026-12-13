package com.example.restaurantfx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RestaurantApp extends Application {
    private ZambezeRestaurant restaurant = new ZambezeRestaurant();
    private Order currentOrder;

    @Override
    public void start (Stage stage) {
        restaurant.addMenuItem(new Food("Lasagna", 8.00, false));
        restaurant.addMenuItem(new Food("Salad", 6.00, true));
        restaurant.addMenuItem(new Beverages("Coca-Cola", 2.50, "Large"));
        currentOrder = restaurant.createOrder();

        ListView<MenuItem> menuList = new ListView<>();
        menuList.getItems().addAll(restaurant.getMenu());
        ListView<MenuItem> orderList = new ListView<>();
        Label totalLabel = new Label("Total : 0.0");
        Button addButton = new Button("Add to order");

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
        VBox menuBox = new VBox(10, new Label("Menu"), menuList, addButton);
        VBox orderBox = new VBox(10, new Label("Your Order"), orderList, totalLabel);
        HBox root = new HBox (20, menuBox, orderBox);
        root.setPadding(new Insets(15));

        stage.setTitle("ZambezeRestaurant");
        stage.setScene(new Scene(root,700, 400));
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
