<%-- 
    Document   : wishlist
    Created on : 25 Dec 2026, 11.08.47
    Author     : maghfiranoura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.furnifyv1.model.Furniture"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset=UTF-8">
        <title>Wishlist Saya</title>
    </head>
    <body>
        <h2>Tambah ke Wishlist</h2>
        <<form action="${pageContext.request.contextPath}/WishlistServlet" method="post">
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
                    <th>Nama Furniture</th>
                    <th>Harga</th>
                    <th>Material</th>
                    <th>Aksi</th>
                </tr>
                <% for (Furniture f : list) { %>
                <tr>
                    <td><%= f.getFurnitureId() %></td>
                    <td><%= f.getName() %></td>
                    <td><%= f.getPrice() %></td>
                    <td><%= f.getMaterial() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/WishlistServlet?action=delete&furnitureId=<%= f.getFurnitureId() %>">Hapus</a>
                    </td>
                </tr>
                <% } %>
        </table>
    <% } else { %>
        <p>Wishlist masih kosong.</p>
    <% } %>
    
    <br>
    <a href="${pageContext.request.contextPath}/index.jsp">Kembali ke Beranda</a>
    </body>
</html>
