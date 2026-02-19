/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menu;

/**
 *
 * @author poorn
 */
public class Sandwich implements MenuItem {
    @Override 
    public String getName() { return "Sandwich"; }
    @Override 
    public double getPrice() { return 700.00; }
}
