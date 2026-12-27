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
import model.Customer;
import model.Order;
import java.sql.ResultSet;
import java.util.ArrayList;

public class OrderDAO {
    
    public ArrayList<Order> getOrdersByCustomerId(int customerId, Customer currentCustomer) {
        JDBC db = new JDBC();
        ArrayList<Order> orderList = new ArrayList<>();
        if (db.isConnected) {
            try {
                ResultSet rs = db.getData(
                    "SELECT * FROM orders WHERE customer_id = " + customerId + " ORDER BY order_date DESC"
                );
                while (rs.next()) {
                    Order o = new Order(rs.getInt("order_id"), currentCustomer);
                    o.updateStatus(rs.getString("status"));
                    orderList.add(o);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return orderList;
    }
    
    public void updateStatus(int orderId, String status) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                db.runQuery("UPDATE orders SET status = '" + status + "' WHERE order_id = " + orderId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    public void checkoutFromCart(int customerId) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                int totalAmount = 0;
                ResultSet rsTotal = db.getData(
                    "SELECT SUM(quantity * unit_price) AS total FROM cart_item WHERE customer_id = " + customerId
                );
                if (rsTotal.next()) {
                    totalAmount = rsTotal.getInt("total");
                }

                if (totalAmount > 0) {
                    db.runQuery("INSERT INTO orders (customer_id, order_date, total_amount, status) VALUES ("
                            + customerId + ", NOW(), " + totalAmount + ", 'Pending')");

                    ResultSet rsLastId = db.getData(
                        "SELECT MAX(order_id) AS last_id FROM orders WHERE customer_id = " + customerId
                    );
                    if (rsLastId.next()) {
                        int newOrderId = rsLastId.getInt("last_id");
                        db.runQuery("INSERT INTO order_detail (order_id, furniture_id, quantity, unit_price, subtotal) "
                                + "SELECT " + newOrderId + ", furniture_id, quantity, unit_price, (quantity * unit_price) "
                                + "FROM cart_item WHERE customer_id = " + customerId);
                    }

                    db.runQuery("DELETE FROM cart_item WHERE customer_id = " + customerId);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
}
