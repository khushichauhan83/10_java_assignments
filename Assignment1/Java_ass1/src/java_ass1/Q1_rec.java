/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */

package java_ass1;

public class Q1_rec extends Q1 {

    private int length;
    private int width;

    public Q1_rec(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Length: " + length +
               ", Width: " + width +
               ", Area: " + getArea();
    }
}

