<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.tubes.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Furniture</title>
</head>
<body>
    <h2>Tambah Furniture</h2>
    <form action="${pageContext.request.contextPath}/furniture" method="post">
        ID: <input type="text" name="furnitureId" required><br>
        Nama: <input type="text" name="name" required><br>
        Harga: <input type="number" name="price" required><br>
        Material: <input type="text" name="material" required><br>
        Stok: <input type="number" name="stock" required><br>
        Room Type: <input type="text" name="roomType" required><br>
        Vibe: <input type="text" name="vibe" required><br>
        <button type="submit">Simpan</button>
    </form>

    <h2>Daftar Furniture</h2>
    <%
        ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("furnitureList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : list) { %>
            <li>
                <%= item.getSummary() %>
                - <a href="${pageContext.request.contextPath}/furniture?id=<%= item.getFurnitureId() %>">Detail</a>
                <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                    <input type="hidden" name="action" value="restock">
                    <input type="number" name="quantity" value="1" min="1" style="width:50px;">
                    <button type="submit">Restock</button>
                </form>
                <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                    <input type="hidden" name="action" value="reduce">
                    <input type="number" name="quantity" value="1" min="1" style="width:50px;">
                    <button type="submit">Kurangi Stok</button>
                </form>
            </li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Belum ada data furniture.</p>
    <% } %>

    <%
        Furniture selected = (Furniture) request.getAttribute("selectedFurniture");
        if (selected != null) {
    %>
        <h3>Detail Terpilih</h3>
        <pre><%= selected.getProductDetails() %></pre>
    <% } %>
</body>
</html>
