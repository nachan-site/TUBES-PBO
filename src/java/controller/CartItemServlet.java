package controller;

import DAO.CartItemDAO;
import java.io.IOException;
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