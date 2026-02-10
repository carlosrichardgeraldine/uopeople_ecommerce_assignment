package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import java.util.List;

public class Order {
    private final String orderID;
    private final Customer customer;
    private final List<Product> products;
    private final double orderTotal;
    private String status;

    public Order(String orderID, Customer customer, List<Product> products) {
        this.orderID = orderID;
        this.customer = customer;
        this.products = products;
        this.orderTotal = calculateTotal();
        this.status = "Pending";
    }

    private double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    public String getSummary() {
        return "Order ID: " + orderID +
                "\nCustomer: " + customer.getName() +
                "\nTotal: $" + orderTotal +
                "\nStatus: " + status;
    }
}
