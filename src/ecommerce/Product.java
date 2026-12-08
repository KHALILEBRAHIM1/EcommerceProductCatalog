package ecommerce;

public class Product {

    int productId;
    String productName;
    String category;
    double price;
    int quantity;

    public Product(int productId, String productName,
                   String category, double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("------------------------");
    }
}      