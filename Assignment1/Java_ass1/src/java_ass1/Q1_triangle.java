/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */
package java_ass1;

public class Q1_triangle extends Q1 {

    private int base;
    private int height;

    public Q1_triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Base: " + base +
               ", Height: " + height +
               ", Area: " + getArea();
    }
}
