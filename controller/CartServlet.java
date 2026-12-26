/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import config.JDBC;
import model.Cart;
import model.CartItem;
import model.Furniture;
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
@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");
        JDBC db = new JDBC();
        
        if(db.isConnected && customerId != null) {
            try {
                if("clear".equals(action)) {
                    db.runQuery("DELETE FROM cart_item WHERE customer id = " + customerId);
                    db.disconnect();
                    response.sendRedirect(request.getContextPath() + "/cart");
                    return;
                }
                Cart cart = new Cart();
                int totalHarga = 0;
                ResultSet rs = db.getData("SELECT ci.*, f.name, f.price FROM cart_item ci "
                        + "JOIN furniture f ON ci.furniture_id = f.furniture_id "
                        + "WHERE ci.customer_id = " + customerId);
                
                while(rs.next()) {
                    Furniture f = new Furniture(
                            rs.getInt("furniture_id"), 
                            rs.getString("name"),
                            null,
                            rs.getInt("price"), 
                            "", 0, "", "", ""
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
        request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    

}
