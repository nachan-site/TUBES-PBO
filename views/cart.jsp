<%-- 
    Document   : cart
    Created on : 25 Dec 2026, 10.42.22
    Author     : maghfiranoura
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.CartItem"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Keranjang Belanja</title>
    </head>
    <body>
        <h2>Keranjang Belanja (Cart)</h2>
        
        <%
            ArrayList<CartItem> list = (ArrayList<CartItem>) request.getAttribute("cartList");
            Integer totalHarga = (Integer) request.getAttribute("totalHarga");
            if(list != null && !list.isEmpty()) {
        %>
        <table border="1" cellpadding="8" cellspacing="0">
            <tr>
                <th>Furniture ID</th>
                <th>Nama Produk</th>
                <th>Harga Satuan</th>
                <th>Jumlah</th>
                <th>Subtotal</th>
                <th>Aksi</th>
            </tr>
            <% for (CartItem item : list) { %>
            <tr>
                <td><%= item.getFurniture().getFurnitureId() %></td>
                <td><%= item.getFurniture().getName() %></td>
                <td><%= item.getUnitPrice() %></td>
                <td>
                    <form action="${pageContext.request.contextPath}/cart-item" method="post" style="display: inline;">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="furnitureId" value="<%= item.getQuantity() %>" min="1" style="width: 60px;" required>
                        <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" style="width: 60px;" required>
                        <button type="submit">Update</button> 
                    </form>
                </td>
                <td>Rp <%= item.calculateSubTotal(item.getQuantity(), item.getUnitPrice()) %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/cart-item?action=delete&furnitureId=<%= item.getFurniture().getFurnitureId() %>">Hapus</a>
                </td>
            </tr>
            <% } %>
        </table>
        
            <h3>Total Harga: Rp <%= (totalHarga != null ? totalHarga : 0) %></h3>
            
            <<form action="${pageContext.request.contextPath}/order" method="post" style="display: inline;">
                <button type="submit">Checkout Sekarang</button>
            </form>
                &nbsp;
                <a href="${pageContext.request.contextPath}/cart?action=clear">Kosongkan Keranjang</a>
            <% } else { %> 
            <p>Keranjang belanja masih kosong.</p>
            <% } %>
            
            <br><br>
            <a href="${pageContext.request.contextPath}/index.jsp">Kembali ke Beranda</a>
    </body>
</html>
