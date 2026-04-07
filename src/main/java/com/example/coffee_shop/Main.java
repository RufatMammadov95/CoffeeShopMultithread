package com.example.coffee_shop;

import com.example.coffee_shop.adapter.CardPayment;
import com.example.coffee_shop.decorator.Espresso;
import com.example.coffee_shop.observer.Customer;
import com.example.coffee_shop.prototype.Order;
import com.example.coffee_shop.singleton.CoffeeShop;
import com.example.coffee_shop.strategy.GoldPricing;
import com.example.coffee_shop.strategy.SilverPricing;
import com.example.coffee_shop.thread.Barista;
import com.example.coffee_shop.template.CappuccinoMaker;
import com.example.coffee_shop.template.EspressoMaker;
import com.example.coffee_shop.template.LatteMaker;

public class Main {

    public static void main(String[] args) {

        CoffeeShop coffeeShop = CoffeeShop.getInstance();

        // --- Start Barista Threads ---
        Thread barista1 = new Thread(new Barista("Ronaldo", coffeeShop));
        Thread barista2 = new Thread(new Barista("Messi", coffeeShop));
        barista1.start();
        barista2.start();

        // --- Customers with Pricing Strategy ---
        Customer customer1 = new Customer("Mbappe", new GoldPricing(), coffeeShop, new Espresso(), 1);
        Customer customer2 = new Customer("Yamal", new SilverPricing(), coffeeShop, new Espresso(), 2);

        // --- Customer Threads placing orders concurrently ---
        Thread customerThread1 = new Thread(customer1);
        Thread customerThread2 = new Thread(customer2);

        customerThread1.start();
        customerThread2.start();

        // --- Prototype Pattern ---
        Order originalOrder = new Order(3, customer1, new Espresso());
        Order clonedOrder = originalOrder.cloneOrder();
  
        clonedOrder.pay(new CardPayment());
        coffeeShop.placeOrder(clonedOrder);

        // --- Template Method Pattern ---
        System.out.println("\n--- Template Method Test ---");
        EspressoMaker espressoMaker = new EspressoMaker();
        espressoMaker.prepareRecipe();

        LatteMaker latteMaker = new LatteMaker();
        latteMaker.prepareRecipe();

        CappuccinoMaker cappuccinoMaker = new CappuccinoMaker();
        cappuccinoMaker.prepareRecipe();
    }
}
