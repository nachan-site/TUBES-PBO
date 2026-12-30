<%-- 
    Document   : sidebar
    Created on : 1 Dec 2026, 21.04.38
    Author     : Inayah
--%>

<%
    String activePage = request.getParameter("activePage");
%>

<!-- Sidebar -->
<aside class="sidebar" id="sidebar">

    <div class="sidebar-header">
        <h2>FURNIFY</h2>

        <button type="button"
                class="sidebar-close"
                id="sidebarClose">
            &times;
        </button>
    </div>

    <div class="sidebar-content">
        <p class="sidebar-label">MENU</p>

        <a href="${pageContext.request.contextPath}/home"
           class="sidebar-link">
            <i class="bi bi-house"></i>
            Home
        </a>

        <a href="${pageContext.request.contextPath}/furniture"
           class="sidebar-link">
            <i class="bi bi-grid"></i>
            Edit Furniture
        </a>
           
        <a href="${pageContext.request.contextPath}/category?action=add"
           class="sidebar-link <%= "category".equals(activePage) || "add-category".equals(activePage) ? "active" : "" %>">
            <i class="bi bi-tags"></i>
            Edit Category
        </a>
           
        <a href="${pageContext.request.contextPath}/logout"
           class="sidebar-link">
            <i class="bi bi-power"></i>
            Logout
        </a>

    </div>
</aside>


<script>
    document.addEventListener("DOMContentLoaded", function () {

        const hamburger = document.getElementById("hamburgerBtn");
        const pageLayout = document.getElementById("pageLayout");
        const closeBtn = document.getElementById("sidebarClose");

        if (!hamburger || !pageLayout) {
            console.error("Hamburger atau pageLayout tidak ditemukan!");
            return;
        }

        hamburger.addEventListener("click", function () {

            pageLayout.classList.toggle("sidebar-hidden");
            hamburger.classList.toggle("active");

            console.log("Sidebar hidden:", 
                pageLayout.classList.contains("sidebar-hidden"));

        });
        
        closeBtn.addEventListener("click", function () {
            pageLayout.classList.add("sidebar-hidden");
            hamburger.classList.remove("active");
        });

    });
</script>

