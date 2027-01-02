<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Furniture - Furnify</title>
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
        <link rel="stylesheet"
              href="http://localhost:8080/FurnifyV1/css/furniture.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/components/topbar.jsp">
        <jsp:param name="activePage" value="furniture"/>
    </jsp:include>

    <div class="page-layout sidebar-hidden" id="pageLayout">
        <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
        <main class="main-content">
            <h1 class="greeting">                   
                Halo <i>Admin</i>!
            </h1>
            <h2>Daftar Furniture</h2>
            <p><a href="${pageContext.request.contextPath}/furniture?action=add">+ Tambah Furniture</a></p>

            <%
                ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("furnitureList");
                if (list != null && !list.isEmpty()) {
            %>
                <ul>
                <% for (Furniture item : list) { %>
                    <li style="margin-bottom: 12px;">
                        <% if (item.getImagePath() != null && !item.getImagePath().isEmpty()) { %>
                            <img src="${pageContext.request.contextPath}/images/furniture/<%= item.getImagePath() %>"
                                 alt="<%= item.getName() %>"
                                 style="max-width:80px; max-height:80px; vertical-align:middle;">
                        <% } %>
                        <strong>[ID: <%= item.getFurnitureId() %>]</strong> <%= item.getSummary() %>
                        - <a href="${pageContext.request.contextPath}/furniture?id=<%= item.getFurnitureId() %>">Detail</a>
                        | <a href="${pageContext.request.contextPath}/furniture?action=edit&id=<%= item.getFurnitureId() %>">Edit</a>
                        <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                            <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                            <input type="hidden" name="action" value="restock">
                            <input type="number" name="quantity" value="1" min="1" style="width:50px;">
                            <button type="submit">Restock</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                            <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                            <input type="hidden" name="action" value="reduce">
                            <input type="number" name="quantity" value="1" min="1" style="width:50px;">
                            <button type="submit">Kurangi Stok</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/furniture" method="post" style="display:inline;">
                            <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                            <input type="hidden" name="action" value="delete">
                            <button type="submit" onclick="return confirm('Hapus furniture ini?')">Hapus</button>
                        </form>
                    </li>
                <% } %>
                </ul>
            <% } else { %>
                <p>Belum ada data furniture.</p>
            <% } %>

            <%
                Furniture selected = (Furniture) request.getAttribute("selectedFurniture");
                if (selected != null) {
            %>
                <h3>Detail Terpilih</h3>
                <% if (selected.getImagePath() != null && !selected.getImagePath().isEmpty()) { %>
                    <img src="<%= selected.getImagePath() %>" alt="<%= selected.getName() %>" style="max-width:200px;"><br>
                <% } %>
                <pre><%= selected.getProductDetails() %></pre>
            <% } %>
        </main>
    </div>
</body>
</html>