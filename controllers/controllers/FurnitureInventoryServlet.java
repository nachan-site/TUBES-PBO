package com.mycompany.tubes.controllers;

import com.mycompany.tubes.Furniture;
import com.mycompany.tubes.FurnitureInventory;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "FurnitureInventoryServlet", urlPatterns = {"/inventory"})
public class FurnitureInventoryServlet extends HttpServlet {

    private FurnitureInventory getInventory(HttpSession session) {
        FurnitureInventory inventory = (FurnitureInventory) session.getAttribute("furnitureInventory");
        if (inventory == null) {
            inventory = new FurnitureInventory();
            session.setAttribute("furnitureInventory", inventory);
        }
        return inventory;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        FurnitureInventory inventory = getInventory(session);

        request.setAttribute("inventoryList", inventory.getList());
        request.getRequestDispatcher("/views/inventory.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        FurnitureInventory inventory = getInventory(session);

        String action = request.getParameter("action");
        String furnitureId = request.getParameter("furnitureId");

        if ("delete".equalsIgnoreCase(action) && furnitureId != null) {
            inventory.deleteList(furnitureId);
        } else if (furnitureId != null && !furnitureId.isEmpty()) {
            String name = request.getParameter("name");
            int price = Integer.parseInt(request.getParameter("price"));
            String material = request.getParameter("material");
            int stock = Integer.parseInt(request.getParameter("stock"));
            String roomType = request.getParameter("roomType");
            String vibe = request.getParameter("vibe");

            Furniture item = new Furniture(furnitureId, name, null, price, material, stock, roomType, vibe);
            inventory.addList(item);
        }

        response.sendRedirect(request.getContextPath() + "/inventory");
    }
}
