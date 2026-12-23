package com.mycompany.tubes.controllers;

import com.mycompany.tubes.Furniture;
import com.mycompany.tubes.SearchService;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "SearchServiceServlet", urlPatterns = {"/search"})
public class SearchServiceServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private ArrayList<Furniture> getSourceList(HttpSession session) {
        ArrayList<Furniture> list = (ArrayList<Furniture>) session.getAttribute("furnitureList");
        return (list != null) ? list : new ArrayList<>();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<Furniture> sourceList = getSourceList(session);

        SearchService searchService = new SearchService(sourceList);

        String category = request.getParameter("category");
        String priceMinParam = request.getParameter("priceMin");
        String priceMaxParam = request.getParameter("priceMax");

        if (category != null && !category.isEmpty()) {
            searchService.filterByCategory(category);
        } else if (priceMinParam != null && !priceMinParam.isEmpty()
                && priceMaxParam != null && !priceMaxParam.isEmpty()) {
            int priceMin = Integer.parseInt(priceMinParam);
            int priceMax = Integer.parseInt(priceMaxParam);
            searchService.filterByPriceRange(priceMin, priceMax);
        }

        request.setAttribute("searchResults", searchService.getResult());
        request.getRequestDispatcher("/views/search.jsp").forward(request, response);
    }
}
