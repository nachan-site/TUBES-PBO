package controller;

import DAO.FurnitureDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Furniture;
import model.ShowProduct;

@WebServlet(name = "ShowProductServlet", urlPatterns = {"/show-product"})
public class ShowProductServlet extends HttpServlet {

    private final FurnitureDAO furnitureDAO = new FurnitureDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");

        ShowProduct selectedProduct = null;
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int furnitureId = Integer.parseInt(idParam);
                Furniture item = furnitureDAO.getFurnitureById(furnitureId);
                selectedProduct = item;
            } catch (NumberFormatException ignored) {
            }
        }

        request.setAttribute("selectedProduct", selectedProduct);
        request.setAttribute("furnitureList", furnitureDAO.getAllFurniture());
        request.getRequestDispatcher("/WEB-INF/views/show-product.jsp").forward(request, response);
    }
}
