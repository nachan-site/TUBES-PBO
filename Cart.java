/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes;

import java.util.ArrayList;

/**
 *
 * @author maghfiranoura
 */
public class Cart {
    private ArrayList<CartItem> cartItems = new ArrayList<>();
    
    public Cart() {
    }
    
    public void addItem(CartItem item) {
        for(int i = 0; i < cartItems.size(); i++) {
            CartItem c = cartItems.get(i);
            if(c.getFurniture() == item.getFurniture()) {
                c.updateQuantity(c.getQuantity() + item.getQuantity());
                return;
            }
        }
        cartItems.add(item);
    }
    
    public void removeItem(CartItem item) {
        cartItems.remove(item);
    }
    
    public int calculateSubTotal(int quantity, int unitPrice) {
        return quantity * unitPrice;
    }
    
    public void clearCart() {
        cartItems.clear();
    }
    
    public ArrayList<CartItem> getCart() {
        return cartItems;
    }
    
    public void printSubTotal() {
        int total = 0;
        for(CartItem item : cartItems) {
            int sub = calculateSubTotal(item.getQuantity(), item.getUnitPrice());
            total += sub;
            System.out.println("- " + item.getFurniture().getName() + " (x" + item.getQuantity() + "): Rp" + sub);
        }
        System.out.println("Total Subtotal Keranjang: Rp" + total);
    }
}
