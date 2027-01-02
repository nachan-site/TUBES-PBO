<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Compare Product - Furnify</title>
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
            <jsp:param name="activePage" value="compare"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content"> 

                <h2>Tambah Produk ke Perbandingan</h2>
                <%
                    ArrayList<Furniture> furnitureList = (ArrayList<Furniture>) request.getAttribute("furnitureList");
                %>
                <form action="${pageContext.request.contextPath}/compare" method="post">
                    Pilih Furniture:
                    <select name="furnitureId" required>
                        <option value="">-- Pilih Furniture --</option>
                        <% if (furnitureList != null) {
                            for (Furniture f : furnitureList) { %>
                            <option value="<%= f.getFurnitureId() %>">[<%= f.getFurnitureId() %>] <%= f.getName() %></option>
                        <%  }
                           } %>
                    </select>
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
                            <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                                <img src="<%= item.getImagePath() %>" alt="<%= item.getName() %>" style="max-width:100px;"><br>
                            <% } %>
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
            </main>
        </div>
</body>
</html>