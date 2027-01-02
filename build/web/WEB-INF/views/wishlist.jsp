<%-- 
    Document   : wishlist
    Created on : 25 Dec 2026, 11.08.47
    Author     : maghfiranoura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Wishlist - Furnify</title>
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
            <jsp:param name="activePage" value="wihlish"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            <main class="main-content">
               <h1 class="greeting">                   
                   Welcome to <i>Wishlist page</i>!
               </h1>
                
                <h2>Tambah ke Wishlist</h2>
                <form action="${pageContext.request.contextPath}/wishlist" method="post">
                    Furniture ID: <input type="number" name="furnitureId" required> 
                    <button type="submit">Simpan ke Wishlist</button>
                </form>

                <hr>

                <h2>Daftar Wishlist Saya</h2>
                <%
                    ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("wishlistItems");
                    if (list != null && !list.isEmpty()) {
                %>
                    <table border="1" cellpadding="8" cellspacing="0">
                        <tr>
                            <th>ID</th>
                            <<th>Gambar</th>
                            <th>Nama Furniture</th>
                            <th>Harga</th>
                            <th>Material</th>
                            <th>Aksi</th>
                        </tr>
                        <% for (Furniture f : list) { %>
                        <tr>
                            <td><%= f.getFurnitureId() %></td>
                            <<td>
                                <% if(f.getImagePath() != null && !f.getImagePath().isEmpty())
                                { %>
                                <img src="${pageContext.request.contextPath}/images/furniture/<%= f.getImagePath() %>" alt="<%= f.getName() %>" width="70">
                                <% } %>
                            </td>
                            <td><%= f.getName() %></td>
                            <td><%= f.getPrice() %></td>
                            <td><%= f.getMaterial() %></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/wishlist?action=delete&furnitureId=<%= f.getFurnitureId() %>">Hapus</a>
                            </td>
                        </tr>
                        <% } %>
                </table>
                <% } else { %>
                    <p>Wishlist masih kosong.</p>
                <% } %>
                
            </main>
        </div>
    </body>
</html>