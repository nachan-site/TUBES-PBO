<%-- 
    Document   : payment
    Created on : 8 Dec 2026, 22.22.44
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Payment Process - Furnify</title>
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
              href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="payment"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
        <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content">
                <section class="payment-page">
                    <div class="payment-container">
                        <div class="order-summary">
                            <h2 class="payment-title">
                                Order Summary
                            </h2>
                            <div class="order-summary-card">
                                <div class="order-summary-card">
                                    <c:choose>
                                        <c:when test="${empty orderDetails}">
                                            <p class="mb-0">Belum ada item untuk Order #${orderId}.</p>
                                        </c:when>
                                        <c:otherwise>
                                            <c:forEach var="item" items="${orderDetails}">
                                                <div class="d-flex justify-content-between align-items-center mb-3">
                                                    <div>
                                                        <strong>${item.furniture.name}</strong><br>
                                                        <small>${item.quantity}x Rp <fmt:formatNumber value="${item.unitPrice}" type="number" groupingUsed="true"/></small>
                                                    </div>
                                                    <strong>
                                                        Rp <fmt:formatNumber value="${item.subTotal}" type="number" groupingUsed="true"/>
                                                    </strong>
                                                </div>
                                            </c:forEach>
                                            <hr>
                                            <div class="d-flex justify-content-between">
                                                <span>Total</span>
                                                <strong>
                                                    Rp <fmt:formatNumber value="${total}" type="number" groupingUsed="true"/>
                                                </strong>
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>
                        
                        <section class="payment-section">

                            <h2 class="payment-method-title">
                                Payment Method
                            </h2>

                            <form action="${pageContext.request.contextPath}/payment" method="post">
                                <input type="hidden" name="orderId" value="${orderId}">

                                <!-- VIRTUAL ACCOUNT -->
                                <div class="payment-option va-option">

                                    <button type="button"
                                            class="payment-option-header"
                                            data-payment-toggle="virtualAccount">

                                        <span>Virtual Account</span>

                                        <i class="bi bi-chevron-down"></i>

                                    </button>

                                    <!-- Preview Logo -->
                                    <div class="payment-preview">
                                        <span class="payment-logo">BCA</span>
                                        <span class="payment-logo">BRI</span>
                                        <span class="payment-logo">BNI</span>
                                        <span class="payment-logo">MANDIRI</span>
                                    </div>

                                    <!-- Pilihan Bank -->
                                    <div id="virtualAccount" class="payment-options-list">

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="BCA">
                                            <span>BCA Virtual Account</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="BRI">
                                            <span>BRI Virtual Account</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="BNI">
                                            <span>BNI Virtual Account</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="Mandiri">
                                            <span>Mandiri Virtual Account</span>
                                        </label>

                                    </div>

                                </div>


                                <!-- E-WALLET -->
                                <div class="payment-option ewallet-option">

                                    <button type="button"
                                            class="payment-option-header"
                                            data-payment-toggle="eWallet">

                                        <span>E-Wallet</span>

                                        <i class="bi bi-chevron-down"></i>

                                    </button>

                                    <!-- Preview Logo -->
                                    <div class="payment-preview">
                                        <span class="payment-logo">GoPay</span>
                                        <span class="payment-logo">OVO</span>
                                        <span class="payment-logo">DANA</span>
                                        <span class="payment-logo">SPay</span>
                                    </div>

                                    <!-- Pilihan E-Wallet -->
                                    <div id="eWallet" class="payment-options-list">

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="GoPay">
                                            <span>GoPay</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="OVO">
                                            <span>OVO</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="DANA">
                                            <span>DANA</span>
                                        </label>

                                        <label class="payment-method-item">
                                            <input type="radio" name="paymentMethod"
                                                   value="ShopeePay">
                                            <span>ShopeePay</span>
                                        </label>

                                    </div>

                                </div>

                                <!-- TOTAL -->
                                <div class="payment-total">
                                    <span>Total:</span>
                                    <strong>
                                        Rp <fmt:formatNumber value="${total != null ? total : 0}" 
                                                          type="number" 
                                                          groupingUsed="true"/>
                                    </strong>
                                </div>

                                <button type="submit" class="pay-button">
                                    Pay
                                </button>

                            </form>

                        </section>   
                    </div>
                </section>
                
            </main>
        <script>
            document.addEventListener("DOMContentLoaded", function () {

                const paymentButtons = document.querySelectorAll(
                    ".payment-option-header"
                );

                paymentButtons.forEach(button => {

                    button.addEventListener("click", function () {

                        const paymentOption = this.closest(".payment-option");

                        paymentOption.classList.toggle("expanded");

                    });

                });

            });
        </script>
    </body>
</html>
