<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.tubes.ShowProduct"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Show Product</title>
</head>
<body>
    <h2>Cari Detail Produk</h2>
    <form action="${pageContext.request.contextPath}/show-product" method="get">
        Furniture ID: <input type="text" name="id" required>
        <button type="submit">Tampilkan</button>
    </form>

    <h2>Detail Produk</h2>
    <%
        ShowProduct selected = (ShowProduct) request.getAttribute("selectedProduct");
        if (selected != null) {
    %>
        <pre><%= selected.getProductDetails() %></pre>
    <% } else { %>
        <p>Masukkan ID produk untuk melihat detail.</p>
    <% } %>
</body>
</html>
