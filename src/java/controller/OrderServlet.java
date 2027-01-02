/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.OrderDAO;
import model.Customer;
import model.Order;
import java.io.IOException;
import java.util.ArrayList;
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

@WebServlet(name = "OrderServlet", urlPatterns = {"/order"})
public class OrderServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        Customer currentCustomer = (Customer) sess.getAttribute("customer");

        if (customerId != null) {
            ArrayList<Order> orderList = orderDAO.getOrdersByCustomerId(customerId, currentCustomer);
            request.setAttribute("orderList", orderList);
        }
        request.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");

        if (customerId != null) {
            if ("updateStatus".equals(action)) {
                int orderId = Integer.parseInt(request.getParameter("orderId"));
                String status = request.getParameter("status");
                orderDAO.updateStatus(orderId, status);
            } else {
                orderDAO.checkoutFromCart(customerId);
            }
        }
        response.sendRedirect(request.getContextPath() + "/order");
    }
}