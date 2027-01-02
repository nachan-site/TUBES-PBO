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
import model.Recommendation;
import model.FurnitureInventory;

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
        String budgetRange = request.getParameter("budgetRange");
        String roomType = request.getParameter("roomType");
        String vibe = request.getParameter("vibe");
        String sort = request.getParameter("sort");
        if (sort == null) {
            sort = "";
        } else {
            sort = sort.trim().toLowerCase();
        }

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
        
        boolean hasFilter = (budgetRange != null && !budgetRange.trim().isEmpty())
        || (roomType != null && !roomType.trim().isEmpty())
        || (vibe != null && !vibe.trim().isEmpty());
        
        ArrayList<Furniture> resultList = furnitureList;
        if (hasFilter) {
            int minBudget = 0;
            int maxBudget = Integer.MAX_VALUE;
            if (budgetRange != null && budgetRange.contains("-")) {
                String[] parts = budgetRange.split("-");
                minBudget = Integer.parseInt(parts[0].trim());
                maxBudget = Integer.parseInt(parts[1].trim());
            }
            
            Recommendation rec = new Recommendation(furnitureList, roomType, vibe, minBudget, maxBudget);
            resultList = rec.getRecommendation();
        }
        
        switch (sort) {
            case "price_asc":
                resultList.sort(java.util.Comparator.comparingInt(Furniture::getPrice));
                break;
            case "price_desc":
                resultList.sort(java.util.Comparator.comparingInt(Furniture::getPrice).reversed());
                break;
            case "name_asc":
                resultList.sort(java.util.Comparator.comparing(
                    f -> f.getName() == null ? "" : f.getName().toLowerCase()
                ));
                break;
            case "name_desc":
                resultList.sort(java.util.Comparator.comparing(
                    (Furniture f) -> f.getName() == null ? "" : f.getName().toLowerCase()
                ).reversed());
                break;
            default:
                // biarkan urutan default dari DB / Recommendation
                break;
        }

        request.setAttribute("activeCat", (cat == null || cat.isEmpty()) ? "all" : cat.toLowerCase());
        request.setAttribute("activeBudgetRange", budgetRange == null ? "" : budgetRange);
        request.setAttribute("activeRoomType", roomType == null ? "" : roomType);
        request.setAttribute("activeVibe", vibe == null ? "" : vibe);
        request.setAttribute("activeSort", sort);
        request.setAttribute("furnitureList", resultList);
        
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}