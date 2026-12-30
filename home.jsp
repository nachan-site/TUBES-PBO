 <%-- 
    Document   : home
    Created on : 30 Nov 2026, 21.04.32
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Furniture"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Home Page - Furnify</title>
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
              href="http://localhost:8080/FurnifyV1/css/home.css">
    </head>
    <body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="home"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content">                
                    <h1 class="greeting">
                        Hi, <i>${sessionScope.customer.name}</i>!
                    </h1>
                
                    
                    <div class="catalog-wrapper">
                        <div class="catalog-toolbar">
                            <%
                                String activeCat = (String) request.getAttribute("activeCat");
                                if (activeCat == null || activeCat.trim().isEmpty()) {
                                    activeCat = "all";
                                } else {
                                    activeCat = activeCat.trim().toLowerCase();
                                }
                            %>
                            <div class="category-pills">
                                <a href="${pageContext.request.contextPath}/home"
                                   class="pill-btn <%= "all".equals(activeCat) ? "active" : "" %>">All</a>
                                <a href="${pageContext.request.contextPath}/home?cat=chair"
                                   class="pill-btn <%= "chair".equals(activeCat) ? "active" : "" %>">Chair</a>
                                <a href="${pageContext.request.contextPath}/home?cat=table"
                                   class="pill-btn <%= "table".equals(activeCat) ? "active" : "" %>">Table</a>
                                <a href="${pageContext.request.contextPath}/home?cat=bed"
                                   class="pill-btn <%= "bed".equals(activeCat) ? "active" : "" %>">Bed</a>
                            </div>
                            <div class="catalog-actions">
                                <button type="button" class="filter-button"><i class="bi bi-sliders"></i> Filter</button>
                                <button type="button" class="sort-btn">Sort by <i class="bi bi-chevron-down"></i></button>
                            </div>
                        </div>

                <%
                    String[] mediaBgClasses = {"bg-red", "bg-cream", "bg-yellow", "bg-blue"};
                    ArrayList<Furniture> list = (ArrayList<Furniture>) request.getAttribute("furnitureList");
                    if (list != null && !list.isEmpty()) {
                %>
                    <div class="furniture-grid">
                        <%
                            for (int i = 0; i < list.size(); i++) {
                                Furniture item = list.get(i);
                                String bgClass = mediaBgClasses[i % mediaBgClasses.length];

                                String rawImg = item.getImagePath();
                                String imgSrc = "";
                                if (rawImg != null && !rawImg.trim().isEmpty()) {
                                    rawImg = rawImg.trim().replaceFirst("^/+", "");
                                    if (rawImg.startsWith("images/furniture/")) {
                                        imgSrc = request.getContextPath() + "/" + rawImg;
                                    } else {
                                        imgSrc = request.getContextPath() + "/images/furniture/" + rawImg;
                                    }
                                }
                                
                        %>
                            <article class="furniture-card">
                                <div class="furniture-media <%= bgClass %>">
                                    <form action="${pageContext.request.contextPath}/wishlist" method="post" style="margin: 0;">
                                        <input type="hidden" name="furnitureId" value="<%= item.getFurnitureId() %>">
                                        <button type="submit" class="wishlist-btn <%= (i % 2 == 0) ? "is-yellow" : "" %>" aria-label="Wishlist">
                                            <i class="bi bi-heart-fill"></i>
                                        </button>
                                    </form>
                                   
                                    <% if (!imgSrc.isEmpty()) { %>
                                        <img src="<%= imgSrc %>" alt="<%= item.getName() %>">
                                    <% } %>
                                </div>

                                <div class="furniture-body">
                                    <div>
                                        <h3 class="furniture-title">
                                            <%= item.getName() %>
                                            
                                            <span class="furniture-price">Rp <%= String.format("%,d", item.getPrice()) %></span>
                                        </h3>
                                        <p class="furniture-desc"><%= item.getProductDetails() != null ? item.getProductDetails() : "" %></p>
                                    </div>
                                     <form action="${pageContext.request.contextPath}/cart-item" method="post" style="display: inline;">
                                        <input type="hidden" name="furnitureId" value="<%=item.getFurnitureId() %>">
                                        <input type="hidden" name="quantity" value="1">
                                        <input type="hidden" name="unitPrice" value="<%=item.getPrice() %>">
                                        <button type="submit" class="cart-btn" aria-label="Detail <%=item.getName() %>">
                                            <i class="bi bi-cart3"></i>
                                        </button>
                                    </form>
                         
                                </div>
                            </article>
                        <% } %>
                    </div>
                <% } else { %>
                    <p class="text-muted mb-0">Belum ada data furniture.</p>
                <% } %>
                    </div>
                
            </main>
        </div>
        
    </body>
</html>
