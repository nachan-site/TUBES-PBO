<%-- 
    Document   : customer
    Created on : 24 Dec 2026, 23.08.40
    Author     : maghfiranoura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.furnifyv1.model.Customer"%>
<!DOCTYPE html>
<html>  
<head>
    <meta charset="UTF-8"> 
    <title>Profil Customer</title>
</head>
    <body>
        <h2>Profil Saya</h2>
        
        <%
            Customer c = (Customer) request.getAttribute("customerData");
            if (c != null) {
        %>
            <p><strong>Customer ID:</strong> <%= c.getCustomerId() %></p>
            <p><strong>Nama:</strong> <%= c.getName() %></p>
            <p><strong>Email:</strong> <%= c.getEmail() %></p>
        
            <hr>
        
            <h3>Update Profil</h3>
            <form action="${pageContext.request.contextPath}/CustomerServlet" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="customerId" value="<%= c.getCustomerId() %>">
                Nama: <input type="text" name="name" value="<%= c.getName() %>" required><br>
                Email: <input type="email" name="email" value="<%= c.getEmail() %>" required><br>
                Alamat: <input type="text" name="address" required><br>
                <button type="submit">Simpan Perubahan</button>
            </form>

            <br>
            <a href="${pageContext.request.contextPath}/CartServlet">Lihat Cart</a> |
            <a href="${pageContext.request.contextPath}/WishlistServlet">Lihat Wishlist</a> |
            <a href="${pageContext.request.contextPath}/OrderServlet">Lihat Pesanan</a> |
            <a href="${pageContext.request.contextPath}/CustomerServlet?action=logout">Logout</a>
        <% } else { %>
            <p>Kamu belum login.</p>
            <a href="${pageContext.request.contextPath}/login.jsp">Login di sini</a>
        <% } %>
            
    </body>
</html>
