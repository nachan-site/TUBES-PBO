<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Service</title>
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

    <h2>Pencarian Produk</h2>
    <%
        ArrayList<Category> categoryList = (ArrayList<Category>) request.getAttribute("categoryList");
        String selectedCat = request.getParameter("category");
    %>
    <form action="${pageContext.request.contextPath}/search" method="get">
        Kategori:
        <select name="category">
            <option value="">-- Semua Kategori --</option>
            <% if (categoryList != null) {
                for (Category cat : categoryList) {
                    boolean isSelected = selectedCat != null && selectedCat.equalsIgnoreCase(cat.getCategoryName());
            %>
                <option value="<%= cat.getCategoryName() %>" <%= isSelected ? "selected" : "" %>>
                    <%= cat.getCategoryName() %>
                </option>
            <%  }
               } %>
        </select><br>
        Harga Min: <input type="number" name="priceMin" value="<%= request.getParameter("priceMin") != null ? request.getParameter("priceMin") : "" %>"><br>
        Harga Max: <input type="number" name="priceMax" value="<%= request.getParameter("priceMax") != null ? request.getParameter("priceMax") : "" %>"><br>
        <button type="submit">Cari</button>
    </form>

    <h2>Hasil Pencarian</h2>
    <%
        ArrayList<Furniture> results = (ArrayList<Furniture>) request.getAttribute("searchResults");
        if (results != null && !results.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : results) { %>
            <li>
                <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                    <img src="<%= item.getImagePath() %>" alt="<%= item.getName() %>" style="max-width:60px; vertical-align:middle;">
                <% } %>
                [<%= item.getFurnitureId() %>] <%= item.getSummary() %>
            </li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Tidak ada produk yang sesuai.</p>
    <% } %>
</body>
</html>
