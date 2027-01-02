<%-- 
    Document   : orders
    Created on : 26 Dec 2026, 21.14.42
    Author     : maghfiranoura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Order"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order - Furnify</title>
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
              href="http://localhost:8080/FurnifyV1/css/orders.css">
    </head>
    <body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="order"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content">
                <h1 class="greeting">
                    Welcome to <i>Order Page</i>!
                </h1>
                
        <h2>Checkout Pesanan Baru</h2>
        <p>Klik tombol di bawah untuk memproses semua barang di keranjang (Cart) menjadi pesanan.</p>
        <form action="${pageContext.request.contextPath}/order" method="post">
            <button type="submit">Checkout Sekarang</button>
        </form>
            
            <hr>
            <h2>Daftar Pesanan Saya</h2>
            <%
                ArrayList<Order> list = (ArrayList<Order>) request.getAttribute("orderList");
                if (list != null && !list.isEmpty()) {
            %>
            <table border="1" cellpadding="8" cellspacing="0">
                <tr>
                    <th>Order ID</th>
                    <th>Tanggal</th>
                    <th>Total</th>
                    <th>Status</th>
                    <th>Aksi</th>   
                </tr>
                <% for (Order o : list) {
                    String status = o.getStatus();
                    boolean isPaid = status != null && status.equalsIgnoreCase("Paid");
                %>
                <tr>
                    <td><%= o.getOrderId() %></td>
                    <td><%= o.getOrderDate() %></td>
                    <td>Rp <%= o.getTotalAmount() %></td>
                    <td><%= status %></td>
                    <td>
                        <% if (isPaid) { %>
                            <a href="${pageContext.request.contextPath}/order-detail?orderId=<%= o.getOrderId() %>">Order Details</a>
                        <% } else { %>
                            <a href="${pageContext.request.contextPath}/payment?orderId=<%= o.getOrderId() %>">Bayar</a>
                        <% } %>
                    </td>
                </tr>
                <% } %>
            </table>
            <% } else { %>
                <p>Belum ada data pesanan.</p>
            <% } %>
            </main>
        </div>
    </body>
</html>
