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
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cart - Furnify</title>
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
            <jsp:param name="activePage" value="cart"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            <main class="main-content">
               <h1 class="greeting">                   
                   Welcome to <i>Cart page</i>!
               </h1>
        
                <h2>Keranjang Belanja</h2>

                <%
                   ArrayList<CartItem> list = (ArrayList<CartItem>) request.getAttribute("cartList");
                   Integer totalHarga = (Integer) request.getAttribute("totalHarga");
                   if (list != null && !list.isEmpty()) {
                %>
                <table border="1" cellpadding="8" cellspacing="0">  
                    <tr>
                        <th>Furniture</th>
                        <th>Gambar</th>
                        <th>Nama Produk</th>
                        <th>Harga Satuan</th>
                        <th>Jumlah</th>
                        <th>Subtotal</th>
                        <th>Aksi</th>
                    </tr>
                    <% for (CartItem item : list) { %>
                    <tr>
                        <td><%= item.getFurniture().getFurnitureId() %></td>
                        <<td>
                            <% if (item.getFurniture().getImagePath() != null && !item.getFurniture().getImagePath().isEmpty())
                            { %>
                            <img src="${pageContext.request.contextPath}/images/furniture/<%= item.getFurniture().getImagePath() %>"
                                alt="<%= item.getFurniture().getName() %>" width="70">
                            <% } %>
                        </td>
                        <td><%= item.getFurniture().getName() %></td>
                        <td><%= item.getUnitPrice() %></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/cart-item" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="furnitureId" value="<%= item.getFurniture().getFurnitureId() %>">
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

                <form action="${pageContext.request.contextPath}/order" method="post" style="display:inline;">
                    <button type="submit">Checkout Sekarang</button>
                </form>
                    &nbsp;
                    <a href="${pageContext.request.contextPath}/cart?action=clear">Kosongkan Keranjang</a>
                <% } else { %>
                    <p>Keranjang belanja masih kosong.</p>
                <% } %>
                
            </main>
        </div>
    </body>
</html>