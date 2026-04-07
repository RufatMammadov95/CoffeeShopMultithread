package com.example.coffee_shop.singleton;

import com.example.coffee_shop.prototype.Order;
import com.example.coffee_shop.thread.OrderQueue;

public class CoffeeShop {
    private static CoffeeShop instance;
    private OrderQueue orderQueue;

    private CoffeeShop() {
        orderQueue = new OrderQueue();
    }

    public static synchronized CoffeeShop getInstance() {
        if (instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }

    public void placeOrder(Order order) {
        System.out.println(order.getCustomer().getName() + " placed order #" + order.getOrderId());
        orderQueue.addOrder(order);
    }

    public Order takeOrder() {
        return orderQueue.getOrder();
    }
}
