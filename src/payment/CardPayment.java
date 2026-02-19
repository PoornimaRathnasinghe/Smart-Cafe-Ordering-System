/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payment;

/**
 *
 * @author poorn
 */
public class CardPayment implements PaymentStrategy {
    @Override 
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " by CARD.");
    }
    @Override 
    public String getMethodName() { return "Card"; }
}
