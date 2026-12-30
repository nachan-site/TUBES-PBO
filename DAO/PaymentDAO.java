/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import model.Payment;
import config.JDBC;
import java.sql.*;
/**
 *
 * @author Inayah
 */
public class PaymentDAO {
    //create
    public int createPayment(int customerId, int orderId, int amount, Date paymentDate, String paymentStatus){
        String sql = "INSERT INTO payment (customer_id, order_id, amount, payment_date, payment_status) VALUE (?,?,?,?,?)";
        
        try (Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1, customerId);
            ps.setInt(2, orderId);
            ps.setInt(3, amount);
            ps.setDate(4, paymentDate);
            ps.setString(5, paymentStatus);
            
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
    
    
    //update
    
    //delete
    public boolean deletePayment(int paymentId, int customerId, int orderId){
        String sql = "DELETE FROM payment WHERE payment_id = ? AND customer_id = ? AND order_id = ?";
        
        try (Connection con = JDBC.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(  1, paymentId);
            ps.setInt(2, customerId);
            ps.setInt(3, orderId);
                                    
            return ps.executeUpdate() > 0;
                    
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
