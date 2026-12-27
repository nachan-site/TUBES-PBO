/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.WishlistDAO;
import model.Wishlist;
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

@WebServlet(name = "WishlistServlet", urlPatterns = {"/wishlist"})
public class WishlistServlet extends HttpServlet {

    private final WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");
        String action = request.getParameter("action");

        if (customerId != null) {
            if ("delete".equals(action)) {
                int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
                wishlistDAO.removeFavorite(customerId, furnitureId);
                response.sendRedirect(request.getContextPath() + "/wishlist");
                return;
            }

            Wishlist wl = wishlistDAO.getWishlistByCustomerId(customerId);
            request.setAttribute("wishlistItems", wl.getFavorites());
        }
        request.getRequestDispatcher("/WEB-INF/views/wishlist.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sess = request.getSession();
        Integer customerId = (Integer) sess.getAttribute("customerId");

        if (customerId != null) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            wishlistDAO.addFavorite(customerId, furnitureId);
        }
        response.sendRedirect(request.getContextPath() + "/wishlist");
    }
}
