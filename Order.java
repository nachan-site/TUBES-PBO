/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnifyv1.model;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author maghfiranoura
 */
public class Order {
    private int orderId;
    private Customer customer;
    private ArrayList<OrderDetail> orderItems;
    private Date orderDate;
    private int totalAmount;
    private String status;
    
    
    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
        this.orderDate = new Date();
        this.totalAmount = 0;
        this.status = "Pending";      
    }
    
    public int getOrderId() {
        return orderId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public Date getOrderDate() {
        return orderDate;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<OrderDetail> getOrderItems() {
        return orderItems;
    }
    
    public void addOrderItem(Furniture furniture, int quantity, int unitPrice) {
        OrderDetail item = new OrderDetail(this.orderId, furniture, quantity, unitPrice);
        this.orderItems.add(item);
        calculateTotalAmount();
    }

    public int calculateTotalAmount() {
        int total = 0;
        for (OrderDetail item : orderItems) {
            total += item.getSubTotal();
        }
        this.totalAmount = total;
        return total;
    }

    public String getOrderDetails() {
        return "Order ID: " + orderId
                + " | Customer: " + customer.getName()
                + " | Date: " + orderDate
                + " | Status: " + status
                + " | Total: " + totalAmount;
    }

    public void payOrder() {
        this.status = "Paid";
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}

