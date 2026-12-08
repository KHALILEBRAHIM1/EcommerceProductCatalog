package ecommerce;

import java.util.ArrayList;

public class ArrayListComparison {

    ArrayList<Product> products = new ArrayList<>();

    // Add Product
    public void addProduct(Product product) {
        products.add(product);
    }

    // Insert Product at Front
    public void insertAtFront(Product product) {
        products.add(0, product);
    }

    // Random Access
    public Product getProductAtIndex(int index) {

        if (index < 0 || index >= products.size()) {
            return null;
        }

        return products.get(index);
    }

    // Display All Products
    public void displayAllProducts() {

        for (Product product : products) {
            product.displayProduct();
        }
    }
}