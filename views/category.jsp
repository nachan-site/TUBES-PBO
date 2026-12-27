<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Category</title>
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

    <%
        Category editCategory = (Category) request.getAttribute("editCategory");
        boolean isEdit = (editCategory != null);
    %>

    <h2><%= isEdit ? "Edit Category" : "Tambah Category" %></h2>
    <form action="${pageContext.request.contextPath}/category" method="post">
        <% if (isEdit) { %>
            <input type="hidden" name="action" value="update">
            Category ID: <input type="number" name="categoryId" value="<%= editCategory.getCategoryId() %>" readonly required><br>
        <% } else { %>
            <input type="hidden" name="action" value="add">
        <% } %>
        Category Name: <input type="text" name="categoryName" value="<%= isEdit && editCategory.getCategoryName() != null ? editCategory.getCategoryName() : "" %>" required><br>
        Description:<br>
        <textarea name="description" rows="3" cols="40" required><%= isEdit && editCategory.getDescription() != null ? editCategory.getDescription() : "" %></textarea><br>
        <button type="submit"><%= isEdit ? "Update Category" : "Simpan Category" %></button>
        <% if (isEdit) { %>
            <a href="${pageContext.request.contextPath}/category">Batal</a>
        <% } %>
    </form>

    <h2>Daftar Category</h2>
    <%
        ArrayList<Category> list = (ArrayList<Category>) request.getAttribute("categoryList");
        if (list != null && !list.isEmpty()) {
    %>
        <ul>
        <% for (Category cat : list) { %>
            <li>
                <strong>[<%= cat.getCategoryId() %>] <%= cat.getCategoryName() %></strong>: <%= cat.getDescription() %>
                - <a href="${pageContext.request.contextPath}/category?action=edit&id=<%= cat.getCategoryId() %>">Edit</a>
                <form action="${pageContext.request.contextPath}/category" method="post" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="categoryId" value="<%= cat.getCategoryId() %>">
                    <button type="submit" onclick="return confirm('Hapus category ini?')">Hapus</button>
                </form>
            </li>
        <% } %>
        </ul>
    <% } else { %>
        <p>Belum ada data category.</p>
    <% } %>
</body>
</html>
