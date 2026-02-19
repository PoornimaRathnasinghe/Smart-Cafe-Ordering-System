/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menu;

/**
 *
 * @author poorn
 */
public class MenuItemFactory {

    public MenuItem createItem(String type) {
        if (type == null) throw new IllegalArgumentException("Type cannot be null");

        return switch (type.toLowerCase()) {
            case "coffee" -> new Coffee();
            case "tea" -> new Tea();
            case "sandwich" -> new Sandwich();
            default -> throw new IllegalArgumentException("Unknown item type: " + type);
        };
    }
}