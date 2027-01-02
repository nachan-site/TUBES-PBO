<%-- 
    Document   : order-detail
    Created on : 30 Dec 2026, 14.15.27
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order Detail - Furnify</title>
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
              href="http://localhost:8080/FurnifyV1/css/order-detail.css">
    </head>
    <body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="order-detail"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content">
               
                <h1 class="greeting">
                    Order <i>#${orderId}</i>!
                </h1>
                
                <c:choose>
                        <c:when test="${empty orderDetails}">
                            <div class="summary-card text-center">
                                <p class="mb-3">Belum ada item pada order ini.</p>
                                <a href="${pageContext.request.contextPath}/home" class="btn-order-action">
                                    Explore Furniture
                                </a>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="order-layout">
                                <div>
                                    <div class="table-head-bar">
                                        <span>Product</span>
                                        <span class="text-center">Quantity</span>
                                        <span class="text-end">Total</span>
                                    </div>

                                    <div class="order-items-stack">
                                        <c:forEach var="item" items="${orderDetails}" varStatus="status">
                                            <c:set var="thumbClass" value="thumb-${status.index % 4}"/>
                                            <div class="order-item-card">
                                                <div class="item-product">
                                                    <div class="item-thumb ${thumbClass}">
                                                        <c:if test="${not empty item.furniture.imagePath}">
                                                            <img src="${pageContext.request.contextPath}/${item.furniture.imagePath}"
                                                                 alt="${item.furniture.name}">
                                                        </c:if>
                                                    </div>
                                                    <div>
                                                        <h2 class="item-name">${item.furniture.name}</h2>
                                                        <p class="item-meta">
                                                            <c:if test="${not empty item.furniture.category}">
                                                                ${item.furniture.category.categoryName}<br>
                                                            </c:if>
                                                            <c:if test="${not empty item.furniture.material}">
                                                                Material: ${item.furniture.material}
                                                            </c:if>
                                                            <c:if test="${not empty item.furniture.vibe}">
                                                                · ${item.furniture.vibe}
                                                            </c:if>
                                                        </p>
                                                    </div>
                                                </div>

                                                <div class="item-qty">
                                                    ${item.quantity}x
                                                </div>

                                                <div class="item-total">
                                                    Rp <fmt:formatNumber value="${item.subTotal}" type="number" groupingUsed="true"/>
                                                </div>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </div>

                                <aside class="summary-card">
                                    <h2 class="summary-title">Order summary</h2>

                                    <div class="summary-row">
                                        <span>Subtotal</span>
                                        <span>Rp <fmt:formatNumber value="${subtotal}" type="number" groupingUsed="true"/></span>
                                    </div>
                                    <div class="summary-row">
                                        <span>Discount</span>
                                        <span>- Rp <fmt:formatNumber value="${discount}" type="number" groupingUsed="true"/></span>
                                    </div>
                                    <div class="summary-row">
                                        <span>Delivery</span>
                                        <span>
                                            <c:choose>
                                                <c:when test="${deliveryFee == 0}">Free</c:when>
                                                <c:otherwise>Rp <fmt:formatNumber value="${deliveryFee}" type="number" groupingUsed="true"/></c:otherwise>
                                            </c:choose>
                                        </span>
                                    </div>

                                    <hr class="summary-divider">

                                    <div class="summary-row summary-total">
                                        <span>Total</span>
                                        <span>Rp <fmt:formatNumber value="${grandTotal}" type="number" groupingUsed="true"/></span>
                                    </div>

                                    <p class="guarantee-note">
                                        <strong>90-day</strong> quality guarantee on all items in our store
                                    </p>

                                    <a href="${pageContext.request.contextPath}/home" class="btn-order-action">
                                        Continue Shopping
                                    </a>
                                </aside>
                            </div>
                        </c:otherwise>
                    </c:choose>
                
            </main>
        </div>        
    </body>
</html>
