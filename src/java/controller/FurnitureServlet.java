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
import model.Furniture;

@WebServlet(name = "FurnitureServlet", urlPatterns = {"/furniture"})
public class FurnitureServlet extends HttpServlet {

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
        
        String action = request.getParameter("action");
        String idParam = request.getParameter("id");

        if ("add".equalsIgnoreCase(action)) {
            request.setAttribute("categoryList", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/WEB-INF/views/add-furniture.jsp").forward(request, response);
            return;
        }

        if ("edit".equalsIgnoreCase(action) && idParam != null && !idParam.isEmpty()) {
            try {
                int furnitureId = Integer.parseInt(idParam);
                Furniture furniture = furnitureDAO.getFurnitureById(furnitureId);
                request.setAttribute("furniture", furniture);
                request.setAttribute("categoryList", categoryDAO.getAllCategories());
                request.getRequestDispatcher("/WEB-INF/views/edit-furniture.jsp").forward(request, response);
                return;
            } catch (NumberFormatException ignored) {
            }
        }

        if (idParam != null && !idParam.isEmpty()) {
            try {
                int furnitureId = Integer.parseInt(idParam);
                Furniture selected = furnitureDAO.getFurnitureById(furnitureId);
                request.setAttribute("selectedFurniture", selected);
            } catch (NumberFormatException ignored) {
            }
        }

        ArrayList<Furniture> furnitureList = furnitureDAO.getAllFurniture();
        request.setAttribute("furnitureList", furnitureList);
        request.getRequestDispatcher("/WEB-INF/views/furniture.jsp").forward(request, response);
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

        if ("restock".equalsIgnoreCase(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            int qty = Integer.parseInt(request.getParameter("quantity"));
            furnitureDAO.restockFurniture(furnitureId, qty);
        } else if ("reduce".equalsIgnoreCase(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            int qty = Integer.parseInt(request.getParameter("quantity"));
            furnitureDAO.reduceStockFurniture(furnitureId, qty);
        } else if ("delete".equalsIgnoreCase(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
            furnitureDAO.deleteFurniture(furnitureId);
        } else if ("update".equalsIgnoreCase(action)) {
            int furnitureId = Integer.parseInt(request.getParameter("furnitureId"));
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

            Furniture updated = new Furniture(
                    furnitureId, name, category, price, material, stock, roomType, vibe, imagePath
            );
            furnitureDAO.updateFurniture(updated);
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

            Furniture newItem = new Furniture(
                    name, category, price, material, stock, roomType, vibe, imagePath
            );
            furnitureDAO.insertFurniture(newItem);
        }

        response.sendRedirect(request.getContextPath() + "/furniture");
    }
}