package ecommerce;

import java.util.LinkedList;

public class ProductList {

    LinkedList<Product> products = new LinkedList<>();

    // Add Product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    // Display All Products
    public void displayAllProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
        }
    }

    // Search Product
    public void searchProduct(int id) {

        for (Product product : products) {

            if (product.productId == id) {
                System.out.println("Product Found:");
                product.displayProduct();
                return;
            }
        }

        System.out.println("Product not found.");
    }
}