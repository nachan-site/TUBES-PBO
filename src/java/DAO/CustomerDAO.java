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
import java.sql.ResultSet;

public class CustomerDAO {
    
    public Customer getCustomerById(int customerId) {
        JDBC db = new JDBC();
        Customer c = null;
        if(db.isConnected) {
            try {
                ResultSet rs = db.getData("SELECT * FROM customer WHERE customer_id = " + customerId);
                if(rs.next()) {
                    c = new Customer(
                            rs.getInt("customer_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("address")
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return c;           
    }
    
    public Customer login(String email, String passwordHash) {
        JDBC db = new JDBC();
        Customer c = null;
        if(db.isConnected) {
            try {
                ResultSet rs = db.getData("SELECT * FROM customer WHERE email = '" + email + "' AND password_hash = '" + passwordHash + "'");
                if(rs.next()) {
                    c = new Customer(
                            rs.getInt("customer_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("address")
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return c;
    }
    
    public void register(String name, String email, String passwordHash, String address) {
        JDBC db = new JDBC();
        if(db.isConnected) {
            try {
                 db.runQuery("INSERT INTO customer (name, email, password_hash, address) VALUES ('"
                        + name + "', '" + email + "', '" + passwordHash + "', '" + address + "')");   
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    public void updateProfile(int customerId, String name, String email, String address) {
        JDBC db = new JDBC();
        if(db.isConnected) {
            try {
                db.runQuery("UPDATE customer SET name = '" + name
                        + "', email = '" + email
                        + "', address = '" + address
                        + "' WHERE customer_id = " + customerId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    
    }
    
    public Customer findByEmail(String email) {
        JDBC db = new JDBC();
        Customer c = null;
        if (db.isConnected) {
            try {
                ResultSet rs = db.getData("SELECT * FROM customer WHERE email = '" + email + "'");
                if (rs.next()) {
                    c = new Customer(
                            rs.getInt("customer_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("address")
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return c;
    }
}