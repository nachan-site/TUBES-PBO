/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.OrderDAO;
import DAO.OrderDetailDAO;
import DAO.PaymentDAO;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Customer;
import model.OrderDetail;

/**
 *
 * @author Inayah
 */
@WebServlet(name = "PaymentServlet", urlPatterns = {"/payment"})
public class PaymentServlet extends HttpServlet {

    private final OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        // cek apakah sudah login
        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String orderIdParam = request.getParameter("orderId");
        int orderId;
        try {
            orderId = Integer.parseInt(orderIdParam);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/order");
            return;
        }
        
        List<OrderDetail> orderDetails = orderDetailDAO.getByOrderId(orderId);
        int total = 0;
        for (OrderDetail item : orderDetails) {
            total += item.getSubTotal();
        }

        request.setAttribute("orderId", orderId);
        request.setAttribute("orderDetails", orderDetails);
        request.setAttribute("total", total);
        
        request.getRequestDispatcher("/WEB-INF/views/payment.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        // cek apakah sudah login
        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String paymentMethod = request.getParameter("paymentMethod");

        List<OrderDetail> orderDetails = orderDetailDAO.getByOrderId(orderId);
        int total = 0;
        for (OrderDetail item : orderDetails) {
            total += item.getSubTotal();
        }
        Customer customer = (Customer) session.getAttribute("customer");
        paymentDAO.createPayment(
            customer.getCustomerId(),
            orderId,
            total,
            Date.valueOf(LocalDate.now()),
            "Paid"
        );
        
        orderDAO.updateStatus(orderId, "Paid");
        response.sendRedirect(request.getContextPath() + "/order-detail?orderId=" + orderId);
    }
}
