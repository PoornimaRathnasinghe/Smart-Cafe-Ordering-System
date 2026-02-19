/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payment;

/**
 *
 * @author poorn
 */
public class QrPayment implements PaymentStrategy {
    @Override 
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " by QR.");
    }
    @Override 
    public String getMethodName() { return "QR"; }
}
