package controller;

import DAO.FurnitureDAO;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.CompareProduct;
import model.Furniture;

@WebServlet(name = "CompareProductServlet", urlPatterns = {"/compare"})
public class CompareProductServlet extends HttpServlet {

    private final FurnitureDAO furnitureDAO = new FurnitureDAO();

    @SuppressWarnings("unchecked")
    private ArrayList<Integer> getCompareIds(HttpSession session) {
        ArrayList<Integer> ids = (ArrayList<Integer>) session.getAttribute("compareIds");
        if (ids == null) {
            ids = new ArrayList<>();
            session.setAttribute("compareIds", ids);
        }
        return ids;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        // cek apakah sudah login
        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
                
        ArrayList<Integer> compareIds = getCompareIds(session);

        CompareProduct compare = new CompareProduct(new ArrayList<>());
        for (int id : compareIds) {
            Furniture item = furnitureDAO.getFurnitureById(id);
            if (item != null) {
                compare.addProduct(item);
            }
        }

        request.setAttribute("comparisonList", compare.getComparisonProduct());
        request.setAttribute("furnitureList", furnitureDAO.getAllFurniture());
        request.getRequestDispatcher("/WEB-INF/views/compare.jsp").forward(request, response);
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
        
        ArrayList<Integer> compareIds = getCompareIds(session);

        String action = request.getParameter("action");
        String furnitureIdParam = request.getParameter("furnitureId");

        if (furnitureIdParam != null && !furnitureIdParam.isEmpty()) {
            try {
                int furnitureId = Integer.parseInt(furnitureIdParam);
                if ("remove".equalsIgnoreCase(action)) {
                    compareIds.removeIf(id -> id == furnitureId);
                } else {
                    Furniture item = furnitureDAO.getFurnitureById(furnitureId);
                    if (item != null && !compareIds.contains(furnitureId)) {
                        compareIds.add(furnitureId);
                    }
                }
            } catch (NumberFormatException ignored) {
            }
        }

        response.sendRedirect(request.getContextPath() + "/compare");
    }
}