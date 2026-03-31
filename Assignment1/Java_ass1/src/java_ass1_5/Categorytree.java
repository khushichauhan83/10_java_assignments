package java_ass1_5;

import java.sql.*;
import java.util.*;

public class Categorytree {

    public static void main(String[] args) {
        try {
            Connection con = (Connection) Dbcon.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Category_Master");

            // Map to store category_id -> Category object
            Map<Integer, Category> categoryMap = new HashMap<>();
            // Map to store child_id -> parent_id
            Map<Integer, Integer> parentMap = new HashMap<>();

            while (rs.next()) {
                int id = rs.getInt("category_id");
                String name = rs.getString("category_name");
                int parentId = rs.getInt("parent_category_id");

                Category category = new Category(id, name);
                categoryMap.put(id, category);

                if (!rs.wasNull()) {
                    parentMap.put(id, parentId);
                }
            }

            // Build hierarchy tree
            List<Category> roots = new ArrayList<>();
            for (Category category : categoryMap.values()) {
                if (parentMap.containsKey(category.id)) {
                    int parentId = parentMap.get(category.id);
                    Category parent = categoryMap.get(parentId);
                    parent.children.add(category);
                } else {
                    roots.add(category); // root category
                }
            }

            // Print all trees (supports multiple roots)
            for (Category root : roots) {
                printCategoryTree(root, 0);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Recursive function to print tree with indentation
    static void printCategoryTree(Category category, int level) {
        if (category == null) return;

        for (int i = 0; i < level; i++) System.out.print("  "); // indentation
        System.out.println(category.name);

        for (Category child : category.children) {
            printCategoryTree(child, level + 1);
        }
    }
}
