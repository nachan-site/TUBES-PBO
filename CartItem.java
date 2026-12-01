/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes;

/**
 *
 * @author maghfiranoura
 */
public class CartItem {
    private Furniture furniture;
    private int quantity;
    private int unitPrice;
    
    public CartItem(Furniture furniture, int quantity) {
        this.furniture = furniture;
        this.quantity = quantity;
        this.unitPrice = furniture.getPrice();
    }
    
    public Furniture getFurniture() {
        return furniture;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public int getUnitPrice() {
        return unitPrice;
    }
    
    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public int calculateSubTotal(int quantity, int unitPrice) {
        return quantity * unitPrice;
    }
    
}
