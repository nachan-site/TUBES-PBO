/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.furnifyv1.controller;

import com.mycompany.furnifyv1.config.JDBC;
import com.mycompany.furnifyv1.model.Cart;
import com.mycompany.furnifyv1.model.CartItem;
import com.mycompany.furnifyv1.model.Furniture;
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
@WebServlet(name = "CartServlet", urlPatterns = {"/CartServlet"})
public class CartServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sess = request.getSession();
        String customerId = (String) sess.getAttribute("customerId");
        String action = request.getParameter("action");
        JDBC db = new JDBC();
        
        if(db.isConnected && customerId != null) {
            try {
                if("clear".equals(action)) {
                    db.runQuery("DELETE FROM cart_item WHERE customer id = '" + customerId + "'");
                    db.disconnect();
                    response.sendRedirect("CartServlet");
                    return;
                }
                Cart cart = new Cart();
                int totalHarga = 0;
                ResultSet rs = db.getData("SELECT ci.*, f.name, f.price FROM cart_item ci "
                        + "JOIN furniture f ON ci.furniture_id = f.furniture_id "
                        + "WHERE ci.customer_id = '" + customerId + "'");
                
                while(rs.next()) {
                    Furniture f = new Furniture(
                            rs.getInt("furniture_id"), rs.getString("name"), "",
                            rs.getInt("price"), "", 0, "", "", ""
                    );
                    int qty = rs.getInt("quantity");
                    CartItem item = new CartItem(f, qty);
                    cart.addItem(item);
                    totalHarga += item.calculateSubTotal(qty, item.getUnitPrice());
                }
                
                request.setAttribute("cartlist", cart.getCart());
                request.setAttribute("totalHarga", totalHarga);
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    

}
