<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.tubes.Category"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Category</title>
</head>
<body>
    <h2>Tambah Category</h2>
    <form action="${pageContext.request.contextPath}/category" method="post">
        Category ID: <input type="text" name="categoryId" required><br>
        Category Name: <input type="text" name="categoryName" required><br>
        Description: <input type="text" name="description" required><br>
        Furniture ID: <input type="text" name="furnitureId" required><br>
        Nama Furniture: <input type="text" name="name" required><br>
        Harga: <input type="number" name="price" required><br>
        Material: <input type="text" name="material" required><br>
        Stok: <input type="number" name="stock" required><br>
        Room Type: <input type="text" name="roomType" required><br>
        Vibe: <input type="text" name="vibe" required><br>
        <button type="submit">Simpan Category</button>
    </form>

    <h2>Daftar Category</h2>
    <%
        ArrayList<Category> list = (ArrayList<Category>) request.getAttribute("categoryList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Category cat : list) { %>
            <li><%= cat.getCategoryId() %> - <%= cat.getCategoryName() %>: <%= cat.getDescription() %></li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Belum ada data category.</p>
    <% } %>
</body>
</html>
