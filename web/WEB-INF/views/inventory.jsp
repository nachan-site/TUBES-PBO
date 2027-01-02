<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Inventory - Furnify</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Averia+Sans+Libre:ital,wght@0,300;0,400;0,700;1,300;1,400;1,700&family=Nunito:wght@400;500;600;700&display=swap"
            rel="stylesheet">
        
        <link rel="stylesheet"
                href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
        
        <link rel="stylesheet"
                 href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="inventory"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content"> 
               
                <h1 class="greeting">
                    Hi <i>Admin</i>!
                </h1>
                    <h2>Tambah ke Inventory</h2>
                    <%
                        ArrayList<Category> categoryList = (ArrayList<Category>) request.getAttribute("categoryList");
                    %>
                    <form action="${pageContext.request.contextPath}/inventory" method="post">
                        Nama: <input type="text" name="name" required><br>
                        Category Name:
                        <select id="categorySelect" required>
                            <option value="">-- Pilih Category --</option>
                            <% if (categoryList != null) {
                                for (Category cat : categoryList) {
                                    String desc = cat.getDescription() != null ? cat.getDescription().replace("\"", "&quot;") : "";
                            %>
                                <option value="<%= cat.getCategoryId() %>" data-description="<%= desc %>">
                                    <%= cat.getCategoryName() %>
                                </option>
                            <%  }
                               } %>
                        </select><br>
                        Category ID: <input type="number" id="categoryId" name="categoryId" readonly required><br>
                        Description:<br>
                        <textarea id="categoryDescription" rows="2" cols="40" readonly></textarea><br>
                        Harga: <input type="number" name="price" min="0" required><br>
                        Material: <input type="text" name="material" required><br>
                        Stok: <input type="number" name="stock" min="0" required><br>
                        Room Type: <input type="text" name="roomType" required><br>
                        Vibe: <input type="text" name="vibe" required><br>
                        Image Path: <input type="text" name="imagePath"><br>
                        <button type="submit">Tambah ke Inventory</button>
                    </form>

                    <h2>Daftar Inventory</h2>
                    <%
                        ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("inventoryList");
                        if (list != null && !list.isEmpty()) {
                    %>
                        <ul>
                        <% for (Furniture item : list) { %>
                            <li>
                                [<%= item.getFurnitureId() %>] - <%= item.getSummary() %>
                                <form action="${pageContext.request.contextPath}/inventory" method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                                    <button type="submit">Hapus</button>
                                </form>
                            </li>
                        <% } %>
                        </ul>
                    <% } else { %>
                        <p>Inventory masih kosong.</p>
                    <% } %>
            </main>
        </div>

    <script>
        (function () {
            var select = document.getElementById("categorySelect");
            var categoryIdInput = document.getElementById("categoryId");
            var descriptionInput = document.getElementById("categoryDescription");

            function syncCategoryFields() {
                var selectedOption = select.options[select.selectedIndex];
                if (selectedOption && selectedOption.value !== "") {
                    categoryIdInput.value = selectedOption.value;
                    descriptionInput.value = selectedOption.getAttribute("data-description") || "";
                } else {
                    categoryIdInput.value = "";
                    descriptionInput.value = "";
                }
            }

            select.addEventListener("change", syncCategoryFields);
            document.addEventListener("DOMContentLoaded", syncCategoryFields);
        })();
    </script>
</body>
</html>