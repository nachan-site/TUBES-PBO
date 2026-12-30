/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author maghfiranoura
 */

import config.JDBC;
import model.Cart;
import model.CartItem;
import model.Furniture;
import java.sql.ResultSet;

public class CartDAO {
    
    public Cart getCartByCustomerId(int customerId) {
        JDBC db = new JDBC();
        Cart cart = new Cart();
        if(db.isConnected) {
            try {
                ResultSet rs = db.getData(
                    "SELECT ci.*, f.name, f.price, f.image_path FROM cart_item ci "
                    + "JOIN furniture f ON ci.furniture_id = f.furniture_id "
                    + "WHERE ci.customer_id = " + customerId
                );
                while (rs.next()) {
                    Furniture f = new Furniture(
                        rs.getInt("furniture_id"),
                        rs.getString("name"),
                        null,
                        rs.getInt("price"),
                        "", 0, "", "",
                        rs.getString("image_path")
                    );

                    CartItem item = new CartItem(f, rs.getInt("quantity"));
                    cart.addItem(item);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return cart;
    }
    
    public int calculateTotalHarga(Cart cart) {
        int totalHarga = 0;
        for(CartItem item : cart.getCart()) {
            totalHarga += item.calculateSubTotal(item.getQuantity(), item.getUnitPrice());
        }
        return totalHarga;
    }
    
    public void clearCart(int customerId) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                db.runQuery("DELETE FROM cart_item WHERE customer_id = " + customerId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    
}