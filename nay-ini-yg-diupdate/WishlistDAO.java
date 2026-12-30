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
import model.Furniture;
import model.Wishlist;
import java.sql.ResultSet;

public class WishlistDAO {
    
    public Wishlist getWishlistByCustomerId(int customerId) {
        JDBC db = new JDBC();
        Wishlist wl = new Wishlist(customerId);
        if (db.isConnected) {
            try {
                ResultSet rs = db.getData(
                    "SELECT f.* FROM wishlist w JOIN furniture f ON w.furniture_id = f.furniture_id "
                    + "WHERE w.customer_id = " + customerId
                );
                while (rs.next()) {
                    Furniture f = new Furniture(
                        rs.getInt("furniture_id"),
                        rs.getString("name"),
                        null,
                        rs.getInt("price"),
                        rs.getString("material"),
                        rs.getInt("stock"),
                        rs.getString("room_type"),
                        rs.getString("vibe"),
                        rs.getString("image_path")
                    );
                    wl.addFavorite(f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
        return wl;
    }
    
    public void addFavorite(int customerId, int furnitureId) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                ResultSet rs = db.getData(
                    "SELECT * FROM wishlist WHERE customer_id = " + customerId
                    + " AND furniture_id = " + furnitureId
                );
                if (!rs.next()) {
                    db.runQuery("INSERT INTO wishlist (customer_id, furniture_id) VALUES ("
                            + customerId + ", " + furnitureId + ")");
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    public void removeFavorite(int customerId, int furnitureId) {
        JDBC db = new JDBC();
        if (db.isConnected) {
            try {
                db.runQuery("DELETE FROM wishlist WHERE customer_id = " + customerId
                        + " AND furniture_id = " + furnitureId);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                db.disconnect();
            }
        }
    }
    
    
    
}