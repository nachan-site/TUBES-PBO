<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<%@page import="model.ShowProduct"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Show Product</title>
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

    <h2>Cari Detail Produk</h2>
    <form action="${pageContext.request.contextPath}/show-product" method="get">
        Furniture ID: <input type="number" name="id" min="1" required>
        <button type="submit">Tampilkan</button>
    </form>

    <h2>Detail Produk</h2>
    <%
        ShowProduct selected = (ShowProduct) request.getAttribute("selectedProduct");
        if (selected != null) {
            if (selected instanceof Furniture) {
                Furniture f = (Furniture) selected;
                if (f.getImagePath() != null && !f.getImagePath().isEmpty()) {
    %>
                    <img src="<%= f.getImagePath() %>" alt="<%= f.getName() %>" style="max-width:200px;"><br>
    <%
                }
            }
    %>
        <pre><%= selected.getProductDetails() %></pre>
    <% } else { %>
        <p>Masukkan ID produk untuk melihat detail.</p>
    <% } %>
</body>
</html>
