package com.mycompany.tubes.controllers;

import com.mycompany.tubes.Furniture;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "FurnitureServlet", urlPatterns = {"/furniture"})
public class FurnitureServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private ArrayList<Furniture> getFurnitureList(HttpSession session) {
        ArrayList<Furniture> list = (ArrayList<Furniture>) session.getAttribute("furnitureList");
        if (list == null) {
            list = new ArrayList<>();
            session.setAttribute("furnitureList", list);
        }
        return list;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<Furniture> furnitureList = getFurnitureList(session);

        String id = request.getParameter("id");
        if (id != null && !id.isEmpty()) {
            for (Furniture item : furnitureList) {
                if (item.getFurnitureId().equals(id)) {
                    request.setAttribute("selectedFurniture", item);
                    break;
                }
            }
        }

        request.setAttribute("furnitureList", furnitureList);
        request.getRequestDispatcher("/views/furniture.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<Furniture> furnitureList = getFurnitureList(session);

        String action = request.getParameter("action");
        String furnitureId = request.getParameter("furnitureId");

        if ("restock".equalsIgnoreCase(action) && furnitureId != null) {
            int qty = Integer.parseInt(request.getParameter("quantity"));
            for (Furniture item : furnitureList) {
                if (item.getFurnitureId().equals(furnitureId)) {
                    item.restock(qty);
                    break;
                }
            }
        } else if ("reduce".equalsIgnoreCase(action) && furnitureId != null) {
            int qty = Integer.parseInt(request.getParameter("quantity"));
            for (Furniture item : furnitureList) {
                if (item.getFurnitureId().equals(furnitureId)) {
                    item.reduceStock(qty);
                    break;
                }
            }
        } else if (furnitureId != null && !furnitureId.isEmpty()) {
            String name = request.getParameter("name");
            int price = Integer.parseInt(request.getParameter("price"));
            String material = request.getParameter("material");
            int stock = Integer.parseInt(request.getParameter("stock"));
            String roomType = request.getParameter("roomType");
            String vibe = request.getParameter("vibe");

            Furniture newItem = new Furniture(furnitureId, name, null, price, material, stock, roomType, vibe);
            furnitureList.add(newItem);
        }

        response.sendRedirect(request.getContextPath() + "/furniture");
    }
}
