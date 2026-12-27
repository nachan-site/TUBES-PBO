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
import java.sql.ResultSet;

public class CartItemDAO {
    
    public void addOrUpdateItem(int customerId, int furnitureId, int quantity, int unitPrice) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                ResultSet rs = db.getData(
                    "SELECT quantity FROM cart_item WHERE customer_id = " + customerId
                    + " AND furniture_id = " + furnitureId
                );
                if (rs.next()) {
                    int newQty = rs.getInt("quantity") + quantity;
                    db.runQuery("UPDATE cart_item SET quantity = " + newQty
                            + " WHERE customer_id = " + customerId
                            + " AND furniture_id = " + furnitureId);
                } else {
                    db.runQuery("INSERT INTO cart_item (customer_id, furniture_id, quantity, unit_price) VALUES ("
                            + customerId + ", " + furnitureId + ", " + quantity + ", " + unitPrice + ")");
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    public void updateQuantity(int customerId, int furnitureId, int quantity) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                db.runQuery("UPDATE cart_item SET quantity = " + quantity
                        + " WHERE customer_id = " + customerId
                        + " AND furniture_id = " + furnitureId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
     
    public void deleteItem(int customerId, int furnitureId) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                db.runQuery("DELETE FROM cart_item WHERE customer_id = " + customerId
                        + " AND furniture_id = " + furnitureId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
     
     
    
}
