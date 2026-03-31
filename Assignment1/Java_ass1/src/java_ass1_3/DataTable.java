/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author root
 */
package java_ass1_3;


import java.util.Hashtable;
import java.util.Scanner;

import java.util.Hashtable;

public class DataTable implements Featurable {

    private int rows;
    private int cols;
    private String[][] table;

    private String foreground = "Black";
    private String background = "White";
    private String font = "Arial";

    // Constructor
    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200) {
            throw new TableException("Rows or Columns cannot exceed 200");
        }
        this.rows = rows;
        this.cols = cols;
        table = new String[rows][cols];
    }

    // Insert value
    public void setValue(int r, int c, String value) {
        table[r][c] = value;
    }

    // Display table
    public void display() {
        System.out.println("\n--- Data Table ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    // Insert Row
    public void insertRow() {
        String[][] newTable = new String[rows + 1][cols];
        for (int i = 0; i < rows; i++)
            newTable[i] = table[i];
        table = newTable;
        rows++;
    }

    // Delete Row
    public void deleteRow() {
        if (rows <= 1) return;
        String[][] newTable = new String[rows - 1][cols];
        for (int i = 0; i < rows - 1; i++)
            newTable[i] = table[i];
        table = newTable;
        rows--;
    }

    // Insert Column
    public void insertColumn() {
        String[][] newTable = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                newTable[i][j] = table[i][j];
        table = newTable;
        cols++;
    }

    // Delete Column
    public void deleteColumn() {
        if (cols <= 1) return;
        String[][] newTable = new String[rows][cols - 1];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols - 1; j++)
                newTable[i][j] = table[i][j];
        table = newTable;
        cols--;
    }

    // Populate from Hashtable
    public void populateFromHashtable(Hashtable<Integer, String> data) {
        int index = 0;
        for (String value : data.values()) {
            table[index / cols][index % cols] = value;
            index++;
            if (index >= rows * cols)
                break;
        }
    }

    // Featurable methods
    public void setForeground(String color) { foreground = color; }
    public void setBackground(String color) { background = color; }
    public void setFont(String font) { this.font = font; }

    public String getForeground() { return foreground; }
    public String getBackground() { return background; }
    public String getFont() { return font; }
    
    
    
    
    
    
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DataTable dt = null;

        try {
            System.out.print("Enter rows: ");
            int r = sc.nextInt();
            System.out.print("Enter columns: ");
            int c = sc.nextInt();

            dt = new DataTable(r, c);

        } catch (TableException e) {
            System.out.println("Exception: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n1.Insert Value");
            System.out.println("2.Display Table");
            System.out.println("3.Insert Row");
            System.out.println("4.Delete Row");
            System.out.println("5.Insert Column");
            System.out.println("6.Delete Column");
            System.out.println("7.Set Colors & Font");
            System.out.println("8.Populate using Hashtable");
            System.out.println("9.Exit");

            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Row: ");
                    int row = sc.nextInt();
                    System.out.print("Col: ");
                    int col = sc.nextInt();
                    System.out.print("Value: ");
                    sc.nextLine();
                    String val = sc.nextLine();
                    dt.setValue(row, col, val);
                    break;

                case 2:
                    dt.display();
                    break;

                case 3:
                    dt.insertRow();
                    break;

                case 4:
                    dt.deleteRow();
                    break;

                case 5:
                    dt.insertColumn();
                    break;

                case 6:
                    dt.deleteColumn();
                    break;

                case 7:
                    System.out.print("Foreground: ");
                    dt.setForeground(sc.next());
                    System.out.print("Background: ");
                    dt.setBackground(sc.next());
                    System.out.print("Font: ");
                    dt.setFont(sc.next());
                    break;

                case 8:
                    Hashtable<Integer, String> ht = new Hashtable<>();
                    ht.put(1, "A");
                    ht.put(2, "B");
                    ht.put(3, "C");
                    ht.put(4, "D");
                    dt.populateFromHashtable(ht);
                    break;

                case 9:
                    System.exit(0);
            }
        }
    }
}

