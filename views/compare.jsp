<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.tubes.Furniture"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Compare Product</title>
</head>
<body>
    <h2>Tambah Produk ke Perbandingan</h2>
    <form action="${pageContext.request.contextPath}/compare" method="post">
        Furniture ID: <input type="text" name="furnitureId" required>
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
