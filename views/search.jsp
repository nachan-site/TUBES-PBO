<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.tubes.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Service</title>
</head>
<body>
    <h2>Pencarian Produk</h2>
    <form action="${pageContext.request.contextPath}/search" method="get">
        Kategori: <input type="text" name="category"><br>
        Harga Min: <input type="number" name="priceMin"><br>
        Harga Max: <input type="number" name="priceMax"><br>
        <button type="submit">Cari</button>
    </form>

    <h2>Hasil Pencarian</h2>
    <%
        ArrayList<Furniture> results = (ArrayList<Furniture>) request.getAttribute("searchResults");
        if (results != null && !results.isEmpty()) {
    %>
        <ul>
        <% for (Furniture item : results) { %>
            <li><%= item.getSummary() %></li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Tidak ada produk yang sesuai.</p>
    <% } %>
</body>
</html>
