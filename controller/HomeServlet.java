package controller;

import DAO.CategoryDAO;
import DAO.FurnitureDAO;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Category;
import model.Customer;
import model.Furniture;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    private final FurnitureDAO furnitureDAO = new FurnitureDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        // cek apakah sudah login
        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        ArrayList<Furniture> furnitureList = furnitureDAO.getAllFurniture();
        String cat = request.getParameter("cat");

        if (cat != null && !cat.trim().isEmpty() && !"all".equalsIgnoreCase(cat)) {
            ArrayList<Furniture> filtered = new ArrayList<>();
            for (Furniture item : furnitureList) {
                Category c = item.getCategory();
                if (c != null && c.getCategoryName() != null
                        && c.getCategoryName().equalsIgnoreCase(cat.trim())) {
                    filtered.add(item);
                }
            }
            furnitureList = filtered;
        }

        request.setAttribute("furnitureList", furnitureList);
        request.setAttribute("categoryList", categoryDAO.getAllCategories());
        request.setAttribute("activeCat", (cat == null || cat.isBlank()) ? "all" : cat.toLowerCase());

        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}