package com.example.restaurantfx;

import java.io.*;
import java.util.ArrayList;

public class ReceiptManager {
    public void saveReceipt(Order order, String filepath) throws IOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(filepath, true))) {
            writer.println("----Receipt----");
            for (MenuItem item : order.getItems()){
                writer.println(item.getDescription() + " - " + item.getPrice());
            }
            writer.println("Total: " + order.getTotal());
            writer.println();
        }
    }
    public ArrayList<String> loadReceipts (String filepath) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))){
            String line;
            while ((line = reader.readLine()) != null ) {
                lines.add(line);
            }
        }
        return lines;
    }
}
