/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ass3.que3;

/**
 *
 * @author root
 */
public class Product {
    
    int id;
    String name;
    double price;
    int stock;
    int categoryId;

    public Product(int id,String name,double price,int stock,int categoryId){
        this.id=id;
        this.name=name;
        this.price=price;
        this.stock=stock;
        this.categoryId=categoryId;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public double getPrice(){ return price; }
    public int getStock(){ return stock; }
    public int getCategoryId(){ return categoryId; }
    
}
