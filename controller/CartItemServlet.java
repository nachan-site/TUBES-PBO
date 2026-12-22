/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.furnifyv1.controller;

import com.mycompany.furnifyv1.config.JDBC;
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
@WebServlet(name = "CartItemServlet", urlPatterns = {"/CartItem"})
public class CartItemServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        String customerId = (String) sess.getAttribute("customerId");
        String action = request.getParameter("action");
        JDBC db = new JDBC();

        if (db.isConnected && customerId != null) {
            if ("delete".equals(action)) {
                String furnitureId = request.getParameter("furnitureId");
                db.runQuery("DELETE FROM cart_item WHERE customer_id = '" + customerId
                        + "' AND furniture_id = '" + furnitureId + "'");
            }
            db.disconnect();
        }
        response.sendRedirect("CartServlet");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");
        JDBC db = new JDBC();

        if (db.isConnected && customerId != null) {
            try {
                int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
                int qty = Integer.parseInt(request.getParameter("quantity"));

                if ("update".equals(action)) {
                    db.runQuery("UPDATE cart_item SET quantity = " + qty
                            + " WHERE customer_id = " + customerId + " AND furniture_id = " + furnitureId);
                } else {
                    int unitPrice = Integer.parseInt(request.getParameter("unitPrice"));
                    Furniture f = new Furniture(furnitureId, "", null, unitPrice, "", 0, "", "", "");
                    CartItem item = new CartItem(f, qty);

                    ResultSet rs = db.getData("SELECT quantity FROM cart_item WHERE customer_id = " + customerId
                            + " AND furniture_id = " + item.getFurniture().getFurnitureId());
                    if (rs.next()) {
                        int newQty = rs.getInt("quantity") + item.getQuantity();
                        db.runQuery("UPDATE cart_item SET quantity = " + newQty
                                + " WHERE customer_id = " + customerId + " AND furniture_id = " + item.getFurniture().getFurnitureId());
                    } else {
                        db.runQuery("INSERT INTO cart_item (customer_id, furniture_id, quantity, unit_price) VALUES ("
                                + customerId + ", " + item.getFurniture().getFurnitureId() + ", "
                                + item.getQuantity() + ", " + item.getUnitPrice() + ")");
                    }
                }
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        response.sendRedirect("CartServlet");
    }
}