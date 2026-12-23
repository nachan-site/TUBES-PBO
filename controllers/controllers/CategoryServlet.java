package com.mycompany.tubes.controllers;

import com.mycompany.tubes.Category;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CategoryServlet", urlPatterns = {"/category"})
public class CategoryServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private ArrayList<Category> getCategoryList(HttpSession session) {
        ArrayList<Category> list = (ArrayList<Category>) session.getAttribute("categoryList");
        if (list == null) {
            list = new ArrayList<>();
            session.setAttribute("categoryList", list);
        }
        return list;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<Category> categoryList = getCategoryList(session);

        request.setAttribute("categoryList", categoryList);
        request.getRequestDispatcher("/views/category.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<Category> categoryList = getCategoryList(session);

        String categoryId = request.getParameter("categoryId");
        String categoryName = request.getParameter("categoryName");
        String description = request.getParameter("description");
        String furnitureId = request.getParameter("furnitureId");
        String name = request.getParameter("name");
        int price = Integer.parseInt(request.getParameter("price"));
        String material = request.getParameter("material");
        int stock = Integer.parseInt(request.getParameter("stock"));
        String roomType = request.getParameter("roomType");
        String vibe = request.getParameter("vibe");

        Category newCategory = new Category(
                categoryId, categoryName, description,
                furnitureId, name, null, price, material, stock, roomType, vibe
        );
        categoryList.add(newCategory);

        response.sendRedirect(request.getContextPath() + "/category");
    }
}
