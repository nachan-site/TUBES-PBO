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

        <a href="${pageContext.request.contextPath}/home"
           class="nav-link ${param.activePage == 'home' ? 'active' : ''}">
            Home
        </a>

        <a href="${pageContext.request.contextPath}/category"
           class="nav-link ${param.activePage == 'category' ? 'active' : ''}">
            Category
        </a>

        <a href="${pageContext.request.contextPath}/collection"
           class="nav-link ${param.activePage == 'collection' ? 'active' : ''}">
            Collection
        </a>

        <a href="${pageContext.request.contextPath}/order"
           class="nav-link ${param.activePage == 'order' ? 'active' : ''}">
            Order
        </a>
    </nav>
           
    <!-- Icon -->
    <div class="topbar-actions">
        
        <a href="${pageContext.request.contextPath}/search"  
           class="action-icon ${param.activePage == 'search' ? 'active' : ''}">
            <i class="bi bi-search"></i> 
        </a>
        
        <a href="${pageContext.request.contextPath}/wishlist"  
           class="action-icon ${param.activePage == 'wishlist' ? 'active' : ''}">
            <i class="bi bi-heart"></i>
        </a>
        
        <a href="${pageContext.request.contextPath}/cart"  
           class="action-icon ${param.activePage == 'cart' ? 'active' : ''}">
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
            if (!indicator) return;

            // Kalau halaman saat ini bukan salah satu nav-link (mis. /cart), sembunyikan indikator
            if (!link) {
                indicator.style.width = "0px";
                indicator.style.opacity = "0";
                return;
            }

            indicator.style.opacity = "1";

            if (!animate) {
                indicator.style.transition = "none";
            }

            indicator.style.width = (link.offsetWidth + 2) + "px";
            indicator.style.transform = "translateX(" + link.offsetLeft + "px)";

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
            moveIndicator(previousLink, false);

            requestAnimationFrame(function () {
                requestAnimationFrame(function () {
                    moveIndicator(activeLink, true);
                });
            });
        } else {
            moveIndicator(activeLink, false);
        }

        window.addEventListener("resize", function () {
            moveIndicator(activeLink, false);
        });
    });
</script>
           
           
