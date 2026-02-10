package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String customerID;
    private final String name;
    private final List<Product> shoppingCart;

    public Customer(String customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.shoppingCart = new ArrayList<>();
    }

    public void addProduct(Product product) {
        shoppingCart.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    public void removeProduct(Product product) {
        shoppingCart.remove(product);
        System.out.println(product.getName() + " removed from cart.");
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : shoppingCart) {
            total += p.getPrice();
        }
        return total;
    }

    public List<Product> getShoppingCart() {
        return shoppingCart;
    }

    public String getName() {
        return name;
    }

    public String getCustomerID() {
        return customerID;
    }
}
