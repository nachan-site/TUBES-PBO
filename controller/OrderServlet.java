/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.furnifyv1.controller;

import com.mycompany.furnifyv1.config.JDBC;
import com.mycompany.furnifyv1.model.Customer;
import com.mycompany.furnifyv1.model.Order;
import java.io.IOException;
import java.sql.ResultSet;
import java.util.ArrayList;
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

@WebServlet(name = "OrderServlet", urlPatterns = {"/OrderServlet"})
public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        Customer currentCustomer = (Customer) sess.getAttribute("customer");
        JDBC db = new JDBC();

        if (db.isConnected && customerId != null) {
            try {
                ArrayList<Order> orderList = new ArrayList<>();
                ResultSet rs = db.getData("SELECT * FROM orders WHERE customer_id = " + customerId + " ORDER BY order_date DESC");

                while (rs.next()) {
                    Order o = new Order(rs.getInt("order_id"), currentCustomer);
                    o.updateStatus(rs.getString("status"));
                    orderList.add(o);
                }

                request.setAttribute("orderList", orderList);
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        request.getRequestDispatcher("orders.jsp").forward(request, response);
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
                if ("updateStatus".equals(action)) {
                    int orderId = Integer.parseInt(request.getParameter("orderId"));
                    String status = request.getParameter("status");
                    db.runQuery("UPDATE orders SET status = '" + status + "' WHERE order_id = " + orderId);
                } else {
                    // Proses Checkout dari cart_item ke orders dan order_detail
                    int totalAmount = 0;

                    ResultSet rsTotal = db.getData("SELECT SUM(quantity * unit_price) AS total FROM cart_item WHERE customer_id = " + customerId);
                    if (rsTotal.next()) {
                        totalAmount = rsTotal.getInt("total");
                    }

                    if (totalAmount > 0) {
                        db.runQuery("INSERT INTO orders (customer_id, order_date, total_amount, status) VALUES ("
                                + customerId + ", NOW(), " + totalAmount + ", 'Pending')");

                        ResultSet rsLastId = db.getData("SELECT MAX(order_id) AS last_id FROM orders WHERE customer_id = " + customerId);
                        if (rsLastId.next()) {
                            int newOrderId = rsLastId.getInt("last_id");
                            db.runQuery("INSERT INTO order_detail (order_id, furniture_id, quantity, unit_price, subtotal) "
                                    + "SELECT " + newOrderId + ", furniture_id, quantity, unit_price, (quantity * unit_price) "
                                    + "FROM cart_item WHERE customer_id = " + customerId);
                        }

                        db.runQuery("DELETE FROM cart_item WHERE customer_id = " + customerId);
                    }
                }
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        response.sendRedirect("OrderServlet");
    }
}

