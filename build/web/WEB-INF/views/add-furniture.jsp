<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add Furniture - Furnify</title>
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
        <jsp:param name="activePage" value="add-furniture"/>
    </jsp:include>

    <div class="page-layout sidebar-hidden" id="pageLayout">
        <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
        <main class="main-content">
            <h1 class="greeting">                   
                Welcome to <i>Cart page</i>!
            </h1>
            <h2>Tambah Furniture</h2>
            <%
                ArrayList<Category> categoryList = (ArrayList<Category>) request.getAttribute("categoryList");
            %>
            <form action="${pageContext.request.contextPath}/furniture" method="post">
                <input type="hidden" name="action" value="add">

                Nama: <input type="text" name="name" required><br><br>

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
                </select><br><br>

                Category ID:
                <input type="number" id="categoryId" name="categoryId" readonly required><br><br>

                Description:<br>
                <textarea id="categoryDescription" rows="3" cols="40" readonly></textarea><br><br>

                Harga: <input type="number" name="price" min="0" required><br><br>
                Material: <input type="text" name="material" required><br><br>
                Stok: <input type="number" name="stock" min="0" required><br><br>
                Room Type: <input type="text" name="roomType" required><br><br>
                Vibe: <input type="text" name="vibe" required><br><br>
                Image Path: <input type="text" name="imagePath" placeholder="contoh: assets/images/chair.jpg"><br><br>

                <button type="submit">Simpan</button>
                <a href="${pageContext.request.contextPath}/furniture">Kembali</a>
            </form>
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