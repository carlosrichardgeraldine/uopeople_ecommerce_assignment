package com.ecommerce;

import com.ecommerce.orders.Order;

public class Main {
     static void main(String[] args) {

        // Create products
        Product p1 = new Product("P001", "Laptop", 1200.00);
        Product p2 = new Product("P002", "Headphones", 150.00);
        Product p3 = new Product("P003", "Mouse", 25.00);

        // Display products
        System.out.println("Available Products:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Create customer
        Customer customer = new Customer("C001", "Alice");

        // Customer adds products to cart
        customer.addProduct(p1);
        customer.addProduct(p3);

        // Display cart total
        System.out.println("\nCart Total: $" + customer.calculateTotal());

        // Customer places order
        Order order = new Order("O1001", customer, customer.getShoppingCart());

        // Display order summary
        System.out.println("\nOrder Summary:");
        System.out.println(order.getSummary());

        // Update order status
        order.updateStatus("Shipped");
        System.out.println("\nUpdated Order Status:");
        System.out.println(order.getSummary());
    }
}
