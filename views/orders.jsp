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
        <title>JSP Page</title>
    </head>
    <body>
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
                <% for (Order o : list) { %>
                <tr>
                    <td><%= o.getOrderId() %></td>
                    <td><%= o.getOrderDate() %></td>
                    <td>Rp <%= o.getTotalAmount() %></td>
                    <td><%= o.getStatus() %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/order" method="post" style="display:inline;">
                            <input type="hidden" name="action" value="updateStatus">
                            <input type="hidden" name="orderId" value="<%= o.getOrderId() %>">
                            <input type="hidden" name="status" value="Paid">
                            <button type="submit">Bayar</button>
                        </form>
                    </td>
                </tr>
                <% } %>
            </table>
            <% } else { %>
                <p>Belum ada data pesanan.</p>
            <% } %>
            
            <br>
            <a ref="${pageContext.request.contextPath}/cart">Kembali ke Cart</a>
              
    </body>
</html>
