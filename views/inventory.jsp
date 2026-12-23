<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.tubes.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Furniture Inventory</title>
</head>
<body>
    <h2>Tambah ke Inventory</h2>
    <form action="${pageContext.request.contextPath}/inventory" method="post">
        ID: <input type="text" name="furnitureId" required><br>
        Nama: <input type="text" name="name" required><br>
        Harga: <input type="number" name="price" required><br>
        Material: <input type="text" name="material" required><br>
        Stok: <input type="number" name="stock" required><br>
        Room Type: <input type="text" name="roomType" required><br>
        Vibe: <input type="text" name="vibe" required><br>
        <button type="submit">Tambah ke Inventory</button>
    </form>

    <h2>Daftar Inventory</h2>
    <%
        ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("inventoryList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : list) { %>
            <li>
                <%= item.getFurnitureId() %> - <%= item.getSummary() %>
                <form action="${pageContext.request.contextPath}/inventory" method="post" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                    <button type="submit">Hapus</button>
                </form>
            </li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Inventory masih kosong.</p>
    <% } %>
</body>
</html>
