package com.example.coffee_shop.thread;

import java.util.LinkedList;
import java.util.Queue;

import com.example.coffee_shop.prototype.Order;

public class OrderQueue {
    private Queue<Order> orders = new LinkedList<>();

    public synchronized void addOrder(Order order) {
        orders.add(order);
        System.out.println("Order #" + order.getOrderId() + " added to queue.");
        notifyAll();
    }

    public synchronized Order getOrder() {
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return orders.poll();
    }
}
