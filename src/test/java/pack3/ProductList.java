package pack3;

import java.util.ArrayList;
import java.util.Collections;

public class ProductList {
    public static void main(String[] args) {
        // Step 1: Create ArrayList and add product names
        ArrayList<String> products = new ArrayList<>();
        products.add("Laptop");
        products.add("Phone");
        products.add("Tablet");
        products.add("Monitor");
        products.add("Keyboard");

        // Step 2: Sort the ArrayList
        Collections.sort(products);

        // Step 3: Display using for-each loop
        System.out.println("Sorted product names:");
        for (String product : products) {
            System.out.println(product);
        }
    }
}

