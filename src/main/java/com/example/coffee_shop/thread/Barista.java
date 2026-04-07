package com.example.coffee_shop.thread;

import com.example.coffee_shop.model.Status;
import com.example.coffee_shop.prototype.Order;
import com.example.coffee_shop.singleton.CoffeeShop;

public class Barista implements Runnable {
    private String name;
    private CoffeeShop coffeeShop;

    public Barista(String name, CoffeeShop coffeeShop) {
        this.name = name;
        this.coffeeShop = coffeeShop;
    }

    @Override
    public void run() {
        while (true) {
            Order order = coffeeShop.takeOrder();

            order.setStatus(Status.PREPARING);
            System.out.println(name + " is preparing order #" + order.getOrderId() +
                    " for " + order.getCustomer().getName());

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            order.setStatus(Status.READY);
            System.out.println(name + " finished order #" + order.getOrderId());
        }
    }
}
