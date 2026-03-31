/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package java_ass1;

/**
 *
 * @author root
 */


public class Java_ass1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Q1 s1 = new Q1_rec("Red", 10, 5);
        Q1 s2 = new Q1_triangle("Blue", 8, 6);

        // 🔹 POLYMORPHISM
        System.out.println(s1.toString());
        System.out.println(s2.toString());

        // 🔹 DOWNCASTING
        if (s1 instanceof Q1_rec) {
            Q1_rec r = (Q1_rec) s1;
            System.out.println("Rectangle Area (Downcasting): " + r.getArea());
        }

        if (s2 instanceof Q1_triangle) {
            Q1_triangle t = (Q1_triangle) s2;
            System.out.println("Triangle Area (Downcasting): " + t.getArea());
        }
    }
    
}
