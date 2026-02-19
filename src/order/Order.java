/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package order;

import java.util.ArrayList;
import java.util.List;
import menu.MenuItem;
import payment.PaymentStrategy;

/**
 *
 * @author poorn
 */
public class Order {
    private final List<MenuItem> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment method not selected");
        }

        double total = getTotal();
        System.out.println("\n--- ORDER SUMMARY ---");
        for (MenuItem item : items) {
            System.out.println(item.getName() + " - Rs. " + item.getPrice());
        }
        System.out.println("Total: Rs. " + total);
        System.out.println("Payment Method: " + paymentStrategy.getMethodName());

        paymentStrategy.pay(total);
        System.out.println("---------------------\n");
    }
}