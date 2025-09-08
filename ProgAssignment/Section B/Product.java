/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shopapp;

/**
 *
 * @author RC_Student_lab
 */

import java.util.ArrayList;

public class Product extends Item {
    private double price;
    private ArrayList<Integer> stockHistory; // advanced array list

    public Product(String name, String code, double price, int initialStock) {
        super(name, code); // call parent constructor
        this.price = price;
        this.stockHistory = new ArrayList<>();
        this.stockHistory.add(initialStock);
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public void restock(int quantity) {
        stockHistory.add(quantity);
    }

    public int getTotalStock() {
        int total = 0;
        for (int q : stockHistory) {
            total += q;
        }
        return total;
    }

    public double getStockValue() {
        return getTotalStock() * price;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Price: R" + price +
               ", Stock: " + getTotalStock() +
               ", Value: R" + getStockValue();
    }
}
