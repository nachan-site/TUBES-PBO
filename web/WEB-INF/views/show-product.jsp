<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<%@page import="model.ShowProduct"%>
<!DOCTYPE html>
<html>
<head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Show Product - Furnify</title>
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
            <jsp:param name="activePage" value="collection"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content"> 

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
            </main>
        </div>
</body>
</html>