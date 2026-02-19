/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.util.Scanner;
import menu.MenuItemFactory;
import order.Order;
import payment.*;

/**
 *
 * @author poorn
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MenuItemFactory factory = new MenuItemFactory();
        Order order = new Order();

        System.out.println("=== Smart Café Ordering System ===");
        System.out.println("Type an item: coffee / tea / sandwich");
        System.out.println("Type 'done' to finish selecting.\n");

        while (true) {
            System.out.print("Enter item: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("done")) break;

            try {
                order.addItem(factory.createItem(input));
                System.out.println("Added: " + input);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\nSelect payment: 1=Cash 2=Card 3=QR");
        System.out.print("Enter choice: ");
        String choice = sc.nextLine().trim();

        PaymentStrategy strategy = switch (choice) {
            case "1" -> new CashPayment();
            case "2" -> new CardPayment();
            case "3" -> new QrPayment();
            default -> new CashPayment();
        };

        order.setPaymentStrategy(strategy);
        order.checkout();

        sc.close();
    }
}
