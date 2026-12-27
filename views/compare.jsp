<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Compare Product</title>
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

    <h2>Tambah Produk ke Perbandingan</h2>
    <%
        ArrayList<Furniture> furnitureList = (ArrayList<Furniture>) request.getAttribute("furnitureList");
    %>
    <form action="${pageContext.request.contextPath}/compare" method="post">
        Pilih Furniture:
        <select name="furnitureId" required>
            <option value="">-- Pilih Furniture --</option>
            <% if (furnitureList != null) {
                for (Furniture f : furnitureList) { %>
                <option value="<%= f.getFurnitureId() %>">[<%= f.getFurnitureId() %>] <%= f.getName() %></option>
            <%  }
               } %>
        </select>
        <button type="submit">Tambah</button>
    </form>

    <h2>Daftar Perbandingan Produk</h2>
    <%
        ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("comparisonList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : list) { %>
            <li>
                <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                    <img src="<%= item.getImagePath() %>" alt="<%= item.getName() %>" style="max-width:100px;"><br>
                <% } %>
                <pre><%= item.getProductDetails() %></pre>
                <form action="${pageContext.request.contextPath}/compare" method="post">
                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                    <button type="submit">Hapus dari Perbandingan</button>
                </form>
            </li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Belum ada produk untuk dibandingkan.</p>
    <% } %>
</body>
</html>
