/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.api;

/**
 *
 * @author MSIS
 */
public class Products {
    private int productID;
    private String productName;
    private String productCategory;
    private double price;
    private int stock;
    
    public Products(){}
    
    public Products(int id, String name, String category, double price, int stock){
        this.productID = id;
        this.productName = name;
        this.productCategory = category;
        this.price = price;
        this.stock = stock;
    }

    public int getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
}
