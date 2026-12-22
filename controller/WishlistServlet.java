/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.furnifyv1.controller;

import com.mycompany.furnifyv1.config.JDBC;
import com.mycompany.furnifyv1.model.Furniture;
import com.mycompany.furnifyv1.model.Wishlist;
import java.io.IOException;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author maghfiranoura
 */
@WebServlet(name = "WishlistServlet", urlPatterns = {"/WishlistServlet"})
public class WishlistServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");
        JDBC db = new JDBC();
        
        if(db.isConnected && customerId != null) {
            try {
                if("delete".equals(action)) {
                    int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
                    db.runQuery("DELETE FROM wishlist WHERE customer_id = " + customerId + " AND furniture_id = " + furnitureId);
                    db.disconnect();
                    response.sendRedirect("WishlistServlet");
                    return;
                }
                
                Wishlist wl = new Wishlist(customerId);
                ResultSet rs = db.getData("SELECT f.* FROM wishlist w JOIN furniture f ON w.furniture_id = f.furniture_id WHERE w.customer_id = " + customerId);
           
                while(rs.next()) {
                    Furniture f = new Furniture(
                            rs.getInt("furniture_id"),
                            rs.getString("name"),
                            null,
                            rs.getInt("price"),
                            rs.getString("material"),
                            rs.getInt("stock"),
                            rs.getString("room_type"),
                            rs.getString("vibe"),
                            rs.getString("color")
                    );
                    wl.addFavorite(f);
                }
                
                request.setAttribute("wishlistItems", wl.getFavorites());
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        request.getRequestDispatcher("wishlist.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        JDBC db = new JDBC();

        if (db.isConnected && customerId != null) {
            try {
                int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
                ResultSet rs = db.getData("SELECT * FROM wishlist WHERE customer_id = " + customerId + " AND furniture_id = " + furnitureId);
                if (!rs.next()) {
                    db.runQuery("INSERT INTO wishlist (customer_id, furniture_id) VALUES (" + customerId + ", " + furnitureId + ")");
                }
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        response.sendRedirect("WishlistServlet");
    }
  
}
