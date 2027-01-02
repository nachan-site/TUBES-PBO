<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Category"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search - Furnify</title>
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
            <jsp:param name="activePage" value="search"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            <main class="main-content">
                <h1 class="greeting">                   
                    Welcome to <i>Search page</i>!
                </h1>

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
            </main>
        </div>
</body>
</html>