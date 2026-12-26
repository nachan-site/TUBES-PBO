/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.mycompany.furnifyv1.config.JDBC;
import com.mycompany.furnifyv1.model.Customer;
import java.io.IOException;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author maghfiranoura
 */
@WebServlet(name = "CustomerServlet", urlPatterns = {"/customer"})
public class CustomerServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    String action = request.getParameter("action");
    HttpSession sess = request.getSession();
    
    if ("logout".equals(action)) {
            sess.invalidate();
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        Integer customerId = (Integer) sess.getAttribute("customerId");
        JDBC db = new JDBC();
        if (db.isConnected && customerId != null) {
            try {
                ResultSet rs = db.getData("SELECT * FROM customer WHERE customer_id = '" + customerId + "'");
                if (rs.next()) {
                    Customer c = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("address")
                    );
                    request.setAttribute("customerData", c);
                }
                db.disconnect();
            } catch (Exception e) {
                db.disconnect();
            }
        }
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
            
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession sess = request.getSession();
        JDBC db = new JDBC();

        if (db.isConnected) {
            try {
                if ("login".equals(action)) {
                    String email = request.getParameter("email");
                    String password = request.getParameter("password");

                    ResultSet rs = db.getData("SELECT * FROM customer WHERE email = '" + email + "' AND password_hash = '" + password + "'");
                    if (rs.next()) {
                        Customer c = new Customer(
                            rs.getInt("customer_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("address")
                        );
                        sess.setAttribute("customer", c);
                        sess.setAttribute("customerId", c.getCustomerId());
                        db.disconnect();
                        response.sendRedirect(request.getContextPath() + "/customer");
                    } else {
                        db.disconnect();
                        response.sendRedirect(request.getContextPath + "/login.jsp");
                    }

                } else if ("update".equals(action)) {
                    int id = Integer.parseInt(request.getParameter("customerId"));
                    String name = request.getParameter("name");
                    String email = request.getParameter("email");
                    String address = request.getParameter("address");

                    db.runQuery("UPDATE customer SET name = '" + name + "', email = '" + email + "', address = '" + address + "' WHERE customer_id = '" + id + "'");
                    
                    Customer c = (Customer) sess.getAttribute("customer");
                    if(c != null) {
                        c.updateProfile(name, email, address);
                    }
                    db.disconnect();
                    response.sendRedirect(request.getContextPath() + "/customer");

                } else {
                    String name = request.getParameter("name");
                    String email = request.getParameter("email");
                    String password = request.getParameter("password");
                    String address = request.getParameter("address");

                    db.runQuery("INSERT INTO customer (customer_id, name, email, password_hash, address) VALUES ('" 
                            + name + "', '" + email + "', '" + password + "', '" + address + "')");
                    db.disconnect();
                    response.sendRedirect(request.getContextPath() + "/login.jsp");
                }
            } catch (Exception e) {
                db.disconnect();
                response.sendRedirect(request.getContextPath + "/login.jsp");
            }
        }
    }
}
