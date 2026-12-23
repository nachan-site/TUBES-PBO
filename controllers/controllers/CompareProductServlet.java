package com.mycompany.tubes.controllers;

import com.mycompany.tubes.CompareProduct;
import com.mycompany.tubes.Furniture;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CompareProductServlet", urlPatterns = {"/compare"})
public class CompareProductServlet extends HttpServlet {

    private CompareProduct getCompareProduct(HttpSession session) {
        CompareProduct compare = (CompareProduct) session.getAttribute("compareProduct");
        if (compare == null) {
            compare = new CompareProduct(new ArrayList<>());
            session.setAttribute("compareProduct", compare);
        }
        return compare;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        CompareProduct compare = getCompareProduct(session);

        request.setAttribute("comparisonList", compare.getComparisonProduct());
        request.setAttribute("furnitureList", session.getAttribute("furnitureList"));
        request.getRequestDispatcher("/views/compare.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        CompareProduct compare = getCompareProduct(session);

        @SuppressWarnings("unchecked")
        ArrayList<Furniture> furnitureList = (ArrayList<Furniture>) session.getAttribute("furnitureList");
        String action = request.getParameter("action");
        String furnitureId = request.getParameter("furnitureId");

        if (furnitureList != null && furnitureId != null) {
            for (Furniture item : furnitureList) {
                if (item.getFurnitureId().equals(furnitureId)) {
                    if ("remove".equalsIgnoreCase(action)) {
                        compare.removeProduct(item);
                    } else {
                        compare.addProduct(item);
                    }
                    break;
                }
            }
        }

        response.sendRedirect(request.getContextPath() + "/compare");
    }
}
