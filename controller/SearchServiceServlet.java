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
import model.Furniture;

@WebServlet(name = "SearchServiceServlet", urlPatterns = {"/search"})
public class SearchServiceServlet extends HttpServlet {

    private final FurnitureDAO furnitureDAO = new FurnitureDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String category = request.getParameter("category");
        String priceMinParam = request.getParameter("priceMin");
        String priceMaxParam = request.getParameter("priceMax");

        Integer priceMin = null;
        Integer priceMax = null;

        if (priceMinParam != null && !priceMinParam.isEmpty()) {
            try {
                priceMin = Integer.parseInt(priceMinParam);
            } catch (NumberFormatException ignored) {
            }
        }
        if (priceMaxParam != null && !priceMaxParam.isEmpty()) {
            try {
                priceMax = Integer.parseInt(priceMaxParam);
            } catch (NumberFormatException ignored) {
            }
        }

        ArrayList<Furniture> results = furnitureDAO.searchFurniture(category, priceMin, priceMax);

        request.setAttribute("searchResults", results);
        request.setAttribute("categoryList", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(request, response);
    }
}
