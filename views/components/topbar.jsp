<%-- 
    Document   : topbar
    Created on : 1 Dec 2026, 19.48.09
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<header class="topbar">
    <!-- hamburger menu -->
    <div class="topbar-left">
        <button id="hamburgerBtn" class="hamburger" type="button">
            <span></span>
            <span></span>
            <span></span>
        </button>
    </div>
    
    <!-- Navigation -->
    <nav class="topbar-nav">
        <span class="nav-indicator"></span>

        <a href="${pageContext.request.contextPath}/HomeServlet"
           class="nav-link ${param.activePage == 'home' ? 'active' : ''}">
            Home
        </a>

        <a href="${pageContext.request.contextPath}/CategoryServlet"
           class="nav-link ${param.activePage == 'category' ? 'active' : ''}">
            Category
        </a>

        <a href="${pageContext.request.contextPath}/CollectionServlet"
           class="nav-link ${param.activePage == 'collection' ? 'active' : ''}">
            Collection
        </a>

        <a href="${pageContext.request.contextPath}/OrderServlet"
           class="nav-link ${param.activePage == 'order' ? 'active' : ''}">
            Order
        </a>
    </nav>
           
    <!-- Icon -->
    <div class="topbar-actions">
        
        <a href="${pageContext.request.contextPath}/SearchServlet"  class="action-icon">
            <i class="bi bi-search"></i> 
        </a>
        
        <a href="${pageContext.request.contextPath}/WishlistServlet"  class="action-icon">
            <i class="bi bi-heart"></i>
        </a>
        
        <a href="${pageContext.request.contextPath}/CartServlet"  class="action-icon">
            <i class="bi bi-cart"></i>
        </a>

    </div>
</header>
            
<script>
    document.addEventListener("DOMContentLoaded", function () {
        const nav = document.querySelector(".topbar-nav");
        if (!nav) return;

        const indicator = nav.querySelector(".nav-indicator");
        const links = nav.querySelectorAll(".nav-link");
        const activeLink = nav.querySelector(".nav-link.active");

        function moveIndicator(link, animate = true) {
            if (!link) return;

            if (!animate) {
                indicator.style.transition = "none";
            }

            indicator.style.width = (link.offsetWidth + 2) + "px";
            indicator.style.transform =
                "translateX(" + link.offsetLeft + "px)";

            if (!animate) {
                indicator.offsetHeight; // Force reflow
                indicator.style.transition = "";
            }
        }

        // Simpan halaman yang sedang aktif sebelum berpindah
        window.addEventListener("pagehide", function () {
            const currentActive = nav.querySelector(".nav-link.active");

            if (currentActive) {
                sessionStorage.setItem(
                    "previousPage",
                    currentActive.getAttribute("href")
                );
            }
        });

        const previousPage = sessionStorage.getItem("previousPage");

        const previousLink = Array.from(links).find(link =>
            link.getAttribute("href") === previousPage
        );

        if (previousLink && activeLink && previousLink !== activeLink) {
            // Letakkan indikator di posisi menu sebelumnya
            moveIndicator(previousLink, false);

            // Jalankan animasi menuju menu aktif
            requestAnimationFrame(function () {
                requestAnimationFrame(function () {
                    moveIndicator(activeLink, true);
                });
            });
        } else if (activeLink) {
            moveIndicator(activeLink, false);
        }

        window.addEventListener("resize", function () {
            moveIndicator(activeLink, false);
        });
    });
</script>
           
           
