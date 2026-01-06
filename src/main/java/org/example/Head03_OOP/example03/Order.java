package org.example.Head03_OOP.example03;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private List<Product> products;
    private boolean isPaid;

    public Order() {
        this.orderId = "None";
        this.products = new ArrayList<>();
        this.isPaid = false;
    }

    public Order(String orderId, boolean isPaid) {
        this.orderId = orderId;
        this.isPaid = isPaid;
    }

    public Order(String orderId, List<Product> products, boolean isPaid) {
        this.orderId = orderId;
        this.products = products;
        this.isPaid = isPaid;
    }

    public String getOrderId() {
        return orderId;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }

}
