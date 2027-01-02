/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import model.Collection;
import config.JDBC;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Inayah
 */
public class CollectionDAO {
    //create
    public int createCollection(int customerId, String name, String description){
        String sql = "INSERT INTO collection (customer_id, name, description) VALUES (?,?,?)";
        
        try (Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1, customerId);
            ps.setString(2, name);
            ps.setString(3, description);
            
            int affectedRows = ps.executeUpdate();
            
            if (affectedRows > 0){
                try (ResultSet rs = ps.getGeneratedKeys()){
                    if (rs.next()){
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        
        return -1;
    }
    
    //read
    public ArrayList<Collection> getCollectionsByCustomer(int customerId){
        ArrayList<Collection> collections = new ArrayList<>();
        
        String sql = "SELECT * FROM collection WHERE customer_id = ?";
        
        try(Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, customerId);
            
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Collection collection = new Collection(
                            rs.getInt("collection_id"),
                            rs.getString("name"),
                            rs.getString("description")
                    );
                    collections.add(collection);                    
                }
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        }
        return collections;
    }
    
    //update
    public boolean updateCollection(int collectionId, int customerId, String name, String description){
        String sql = "UPDATE collection SET name = ?, description = ? "
                + "WHERE collection_id = ? AND customer_id = ?";
        try(Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setInt(3, collectionId);
            ps.setInt(4, customerId);
            
            return ps.executeUpdate() > 0;
               
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    //delete
    public boolean deleteCollection(int collectionId, int customerId){
        String sql = "DELETE FROM collection "
                + "WHERE collection_id = ? AND customer_id = ?";
        try(Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, collectionId);
            ps.setInt(2, customerId);
            
            return ps.executeUpdate() > 0;
               
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
