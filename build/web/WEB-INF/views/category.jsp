<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Category - Furnify</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Averia+Sans+Libre:ital,wght@0,300;0,400;0,700;1,300;1,400;1,700&family=Nunito:wght@400;500;600;700&display=swap"
            rel="stylesheet">
        
        <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
        
        <link 
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" 
            rel="stylesheet" 
            integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" 
            crossorigin="anonymous">
        
        <link rel="stylesheet"
              href="http://localhost:8080/FurnifyV1/css/style.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/components/topbar.jsp">
        <jsp:param name="activePage" value="category"/>
    </jsp:include>

    <div class="page-layout sidebar-hidden" id="pageLayout">
        <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />

        <main class="main-content">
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
        </main>
    </div>
</body>
</html>