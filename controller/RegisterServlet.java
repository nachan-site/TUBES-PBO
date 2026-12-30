/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.CustomerDAO;
import model.Customer;
import util.HashUtil;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Inayah
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String address = request.getParameter("address");
        
        name = (name != null) ? name.trim() : "";
        email = (email != null) ? email.trim().toLowerCase() : "";
        address = (address != null) ? address.trim() : "";
        
        // 1. Validasi input
        if (name.isEmpty() || email.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("error", "Name, Email, and Password are required!");
            request.setAttribute("name", name);
            request.setAttribute("email", email);
            request.setAttribute("address", address);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        CustomerDAO dao = new CustomerDAO();

        // 2. Cek apakah email sudah terdaftar
        if (dao.findByEmail(email) != null) {
            request.setAttribute("error", "Email is already registered!");
            request.setAttribute("name", name);
            request.setAttribute("email", email);
            request.setAttribute("address", address);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // 3. Hash password dengan SHA-256 sebelum disimpan
        String passwordHash = HashUtil.sha256(password);
        dao.register(name, email, passwordHash, address);

        // 4. Ambil data customer yang baru dibuat (agar punya customer_id) lalu set session
        Customer created = dao.findByEmail(email);
        if (created != null) {
            HttpSession session = request.getSession();
            session.setAttribute("customer", created);
            session.setAttribute("customer", created.getCustomerId());
            response.sendRedirect(request.getContextPath() + "/home");
        } else {
            response.sendRedirect(request.getContextPath() + "/login?registered=1");
        }
    }
}
