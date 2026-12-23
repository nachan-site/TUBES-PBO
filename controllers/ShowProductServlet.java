package com.mycompany.tubes.controllers;

import com.mycompany.tubes.Furniture;
import com.mycompany.tubes.ShowProduct;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ShowProductServlet", urlPatterns = {"/show-product"})
public class ShowProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        @SuppressWarnings("unchecked")
        ArrayList<Furniture> furnitureList = (ArrayList<Furniture>) session.getAttribute("furnitureList");
        String furnitureId = request.getParameter("id");

        ShowProduct selectedProduct = null;
        if (furnitureList != null && furnitureId != null) {
            for (Furniture item : furnitureList) {
                if (item.getFurnitureId().equals(furnitureId)) {
                    selectedProduct = item;
                    break;
                }
            }
        }

        request.setAttribute("selectedProduct", selectedProduct);
        request.setAttribute("furnitureList", furnitureList);
        request.getRequestDispatcher("/views/show-product.jsp").forward(request, response);
    }
}
