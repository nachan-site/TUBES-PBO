package controller;

import DAO.CategoryDAO;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Category;

@WebServlet(name = "CategoryServlet", urlPatterns = {"/category"})
public class CategoryServlet extends HttpServlet {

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

        if ("edit".equalsIgnoreCase(action) && idParam != null && !idParam.isEmpty()) {
            try {
                int categoryId = Integer.parseInt(idParam);
                Category editCategory = categoryDAO.getCategoryById(categoryId);
                request.setAttribute("editCategory", editCategory);
            } catch (NumberFormatException ignored) {
            }
        }

        ArrayList<Category> categoryList = categoryDAO.getAllCategories();
        request.setAttribute("categoryList", categoryList);
        request.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(request, response);
        
        if ("add".equalsIgnoreCase(action)) {
            request.setAttribute("activePage", "add-category");
            request.getRequestDispatcher("/WEB-INF/views/add-category.jsp").forward(request, response);
            return;
        }

        request.setAttribute("activePage", "category");
        request.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(request, response);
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

        if ("update".equalsIgnoreCase(action)) {
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            String categoryName = request.getParameter("categoryName");
            String description = request.getParameter("description");

            Category category = new Category(categoryId, categoryName, description);
            categoryDAO.updateCategory(category);
        } else if ("delete".equalsIgnoreCase(action)) {
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            categoryDAO.deleteCategory(categoryId);
        } else {
            String categoryName = request.getParameter("categoryName");
            String description = request.getParameter("description");

            Category newCategory = new Category(categoryName, description);
            categoryDAO.insertCategory(newCategory);
        }

        response.sendRedirect(request.getContextPath() + "/category");
    }
}