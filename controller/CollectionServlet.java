/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import DAO.CollectionDAO;
import model.Collection;
import model.Customer;
import java.util.ArrayList;
/**
 *
 * @author Inayah
 */
@WebServlet(name = "CollectionServlet", urlPatterns = {"/collection"})
public class CollectionServlet extends HttpServlet {
    private CollectionDAO collectionDAO = new CollectionDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        // cek apakah sudah login
        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        Customer customer = (Customer) session.getAttribute("customer");
        int customerId = customer.getCustomerId();
        
        ArrayList<Collection> collections = collectionDAO.getCollectionsByCustomer(customerId);
        
        request.setAttribute("collections", collections);
        request.getRequestDispatcher("/WEB-INF/views/collection.jsp").forward(request, response);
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
        
        //ambil data dari customer dari session
        Customer customer = (Customer) session.getAttribute("customer");
        int customerId = customer.getCustomerId();
        
        //ambil data dari form
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        
        //validasi input
        if (name == null || name.trim().isEmpty() || description == null || description.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/collection");
            return;
        }
        
        //simpan collection ke database
        int collectionId = collectionDAO.createCollection(customerId, name.trim(), description.trim());
        
        //redirect setelah berhasil
        if (collectionId != -1) {
            response.sendRedirect("collection?status=success");
        } else {
            response.sendRedirect("collection?status=error");
        }
    }
}
