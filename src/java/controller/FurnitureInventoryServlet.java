package controller;

import DAO.CategoryDAO;
import DAO.FurnitureDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Category;
import model.Furniture;

@WebServlet(name = "FurnitureInventoryServlet", urlPatterns = {"/inventory"})
public class FurnitureInventoryServlet extends HttpServlet {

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
        request.setAttribute("inventoryList", furnitureDAO.getAllFurniture());
        request.setAttribute("categoryList", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/WEB-INF/views/inventory.jsp").forward(request, response);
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
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("delete".equalsIgnoreCase(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            furnitureDAO.deleteFurniture(furnitureId);
        } else {
            String name = request.getParameter("name");
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            int price = Integer.parseInt(request.getParameter("price"));
            String material = request.getParameter("material");
            int stock = Integer.parseInt(request.getParameter("stock"));
            String roomType = request.getParameter("roomType");
            String vibe = request.getParameter("vibe");
            String imagePath = request.getParameter("imagePath");

            Category category = new Category();
            category.setCategoryId(categoryId);

            Furniture item = new Furniture(
                    name, category, price, material, stock, roomType, vibe, imagePath
            );
            furnitureDAO.insertFurniture(item);
        }

        response.sendRedirect(request.getContextPath() + "/inventory");
    }
}