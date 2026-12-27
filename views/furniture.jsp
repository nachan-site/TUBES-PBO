<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Furniture</title>
</head>
<body>
    <nav>
        <a href="${pageContext.request.contextPath}/furniture">Furniture</a> |
        <a href="${pageContext.request.contextPath}/category">Category</a> |
        <a href="${pageContext.request.contextPath}/inventory">Inventory</a> |
        <a href="${pageContext.request.contextPath}/search">Search</a> |
        <a href="${pageContext.request.contextPath}/compare">Compare</a> |
        <a href="${pageContext.request.contextPath}/show-product">Show Product</a>
    </nav>
    <hr>

    <h2>Daftar Furniture</h2>
    <p><a href="${pageContext.request.contextPath}/furniture?action=add">+ Tambah Furniture</a></p>

    <%
        ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("furnitureList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : list) { %>
            <li style="margin-bottom: 12px;">
                <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                    <img src="<%= item.getImagePath() %>" alt="<%= item.getName() %>" style="max-width:80px; max-height:80px; vertical-align:middle;">
                <% } %>
                <strong>[ID: <%= item.getFurnitureId() %>]</strong> <%= item.getSummary() %>
                - <a href="${pageContext.request.contextPath}/furniture?id=<%= item.getFurnitureId() %>">Detail</a>
                | <a href="${pageContext.request.contextPath}/furniture?action=edit&id=<%= item.getFurnitureId() %>">Edit</a>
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
                <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                    <input type="hidden" name="action" value="delete">
                    <button type="submit" onclick="return confirm('Hapus furniture ini?')">Hapus</button>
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
        <% if (selected.getImagePath() != null && !selected.getImagePath().isEmpty()) { %>
            <img src="<%= selected.getImagePath() %>" alt="<%= selected.getName() %>" style="max-width:200px;"><br>
        <% } %>
        <pre><%= selected.getProductDetails() %></pre>
    <% } %>
</body>
</html>
