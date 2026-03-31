package com.mycompany.ass3.que4;

public class Book {

int id;
String name;
double price;

public Book(int id,String name,double price){
this.id=id;
this.name=name;
this.price=price;
}

public int getId(){
return id;
}

public String getName(){
return name;
}

public double getPrice(){
return price;
}

}