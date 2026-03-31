/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_ass1_5;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author root
 */
public class Category {
    
    int id;
    String name;
    List<Category> children = new ArrayList<>();

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
}
