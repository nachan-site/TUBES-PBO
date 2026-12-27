/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.CartItemDAO;
import java.io.IOException;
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

@WebServlet(name = "CartItemServlet", urlPatterns = {"/cart-item"})
public class CartItemServlet extends HttpServlet {

    private final CartItemDAO cartItemDAO = new CartItemDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");

        if (customerId != null && "delete".equals(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            cartItemDAO.deleteItem(customerId, furnitureId);
        }
        response.sendRedirect(request.getContextPath() + "/cart");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");

        if (customerId != null) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            int qty = Integer.parseInt(request.getParameter("quantity"));

            if ("update".equals(action)) {
                cartItemDAO.updateQuantity(customerId, furnitureId, qty);
            } else {
                int unitPrice = Integer.parseInt(request.getParameter("unitPrice"));
                cartItemDAO.addOrUpdateItem(customerId, furnitureId, qty, unitPrice);
            }
        }
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
