/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.CustomerDAO;
import model.Customer;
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
@WebServlet(name = "CustomerServlet", urlPatterns = {"/customer"})
public class CustomerServlet extends HttpServlet {

    private final CustomerDAO customerDAO = new CustomerDAO();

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
        if (customerId != null) {
            Customer c = customerDAO.getCustomerById(customerId);
            request.setAttribute("customerData", c);
        }
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        HttpSession sess = request.getSession();

        if ("login".equals(action)) {
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            Customer c = customerDAO.login(email, password);
            if (c != null) {
                sess.setAttribute("customer", c);
                sess.setAttribute("customerId", c.getCustomerId());
                response.sendRedirect(request.getContextPath() + "/customer");
            } else {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
            }

        } else if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("customerId"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String address = request.getParameter("address");

            customerDAO.updateProfile(id, name, email, address);

            Customer c = (Customer) sess.getAttribute("customer");
            if (c != null) {
                c.updateProfile(name, email, address);
            }
            response.sendRedirect(request.getContextPath() + "/customer");

        } else {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String address = request.getParameter("address");

            customerDAO.register(name, email, password, address);
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

}
