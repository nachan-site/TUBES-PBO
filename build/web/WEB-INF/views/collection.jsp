<%-- 
    Document   : collection
    Created on : 1 Dec 2026, 19.58.33
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Collection Room - Furnify</title>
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
              href="http://localhost:8080/FurnifyV1/css/collection.css">
    </head>
    <body>
        <jsp:include page="/WEB-INF/views/components/topbar.jsp">
            <jsp:param name="activePage" value="collection"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            <main class="main-content">                
                <%--tampilan pertama--%>
                
                
                <section id="collectionHome" class="collection-home">
                    <div class="collection-header">
                        <h1 class="greeting">
                            Welcome to <i>Room Collection page!</i>
                        </h1>
                        <%--button add--%>
                        <button type="button" class="add-collection-button"
                                data-bs-toggle="modal" data-bs-target="#addCollectionModal">
                            + Add Collection
                        </button>
                    </div>
                    <%--card add--%>                   
                    <div class="collection-card-list">
                        <button type="button" class="add-collection-card"
                                data-bs-toggle="modal" data-bs-target="#addCollectionModal">
                            <span class="plus-icon">+</span>
                            <span>Add<br>Collection</span>
                        </button>
                        <%-- list card --%>
                        <c:forEach var="collection" items="${collections}" varStatus="status">
                            <c:set var="colorIndex" value="${status.index % 5}" />
                            <c:set var="cardTheme" value="${colorIndex == 0 ? 'theme-cream' : (colorIndex == 1 ? 'theme-blue' : (colorIndex == 2 ? 'theme-yellow' : (colorIndex == 3 ? 'theme-pink' : 'theme-red')))}" />

                            <div class="collection-card ${cardTheme}" data-collection="${collection.collectionId}">
                                <h2>${collection.name}</h2>
                                <div class="collection-card-image"></div>
                                <p>${collection.description}</p>
                            </div>
                        </c:forEach>                                         
                    </div>
                </section>
 
                <%--tampilan saat diklik--%>
                <section id="collectionDetail" class="collection-detail d-none">
                    <button type="button" id="backToCollections" class="collection-back">
                        <i class="bi bi-arrow-left"></i>
                        Back To Collections
                    </button>
                    
                    <div class="collection-tabs">
                        <c:forEach var="collection" items="${collections}" varStatus="status">
                            <button type="button" class="collection-tab" 
                                    data-collection="${collection.collectionId}">
                                <span>${collection.name}</span>
                            </button>
                        </c:forEach>                                                                       
                    </div>

                    <div class="collection-contents">
                        <c:forEach var="collection" items="${collections}">

                            <div class="collection-content d-none"
                                 id="content-${collection.collectionId}">

                                <%-- Furniture milik collection ini --%>

                            </div>

                        </c:forEach>
                    </div>                    
                </section>
                <%--form add collection--%>
               
                <div class="modal fade" id="addCollectionModal" tabindex="-1"
                     aria-labelledby="addCollectionLabel" aria-hidden="true">

                    <div class="modal-dialog modal-dialog-centered">
                        <div class="modal-content">

                            <form method="POST" action="${pageContext.request.contextPath}/collection">

                                <div class="modal-header">
                                    <h5 class="modal-title" id="addCollectionLabel">
                                        Create New Collection
                                    </h5>
                                    <button type="button" class="btn-close"
                                            data-bs-dismiss="modal"></button>
                                </div>

                                <div class="modal-body">

                                    <!-- Collection Name -->
                                    <div class="mb-3">
                                        <label for="collectionName" class="form-label">
                                            Collection Name
                                        </label>

                                        <input type="text"
                                               class="form-control"
                                               id="collectionName"
                                               name="name"
                                               placeholder="Enter collection name"
                                               required>
                                    </div>

                                    <!-- Description -->
                                    <div class="mb-3">
                                        <label for="collectionDescription" class="form-label">
                                            Description
                                        </label>

                                        <textarea class="form-control"
                                                  id="collectionDescription"
                                                  name="description"
                                                  rows="4"
                                                  placeholder="Describe your collection..."
                                                  required></textarea>
                                    </div>

                                </div>

                                <div class="modal-footer">
                                    <button type="button" class="btn btn-secondary"
                                            data-bs-dismiss="modal">
                                        Cancel
                                    </button>

                                    <button type="submit" class="btn btn-danger">
                                        Create Collection
                                    </button>
                                </div>

                            </form>

                        </div>
                    </div>
                </div>

            </main>
        </div>      
            <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>    
                <script>
                    document.addEventListener("DOMContentLoaded", function () {

                        const collectionHome = document.getElementById("collectionHome");
                        const collectionDetail = document.getElementById("collectionDetail");
                        const backButton = document.getElementById("backToCollections");

                        const collectionCards = document.querySelectorAll(".collection-card");
                        const collectionTabs = document.querySelectorAll(".collection-tab");
                        const collectionContents = document.querySelectorAll(".collection-content");

                        // Fungsi memilih collection
                        function selectCollection(collectionId) {

                            // Tampilkan halaman detail
                            collectionHome.classList.add("d-none");
                            collectionDetail.classList.remove("d-none");

                            // Atur tab yang aktif
                            collectionTabs.forEach(tab => {
                                tab.classList.toggle(
                                    "active",
                                    tab.dataset.collection === String(collectionId)
                                );
                            });

                            // Tampilkan konten sesuai collection yang dipilih
                            collectionContents.forEach(content => {
                                content.classList.toggle(
                                    "d-none",
                                    content.id !== "content-" + collectionId
                                );
                            });
                        }

                        // Klik kartu collection di halaman awal
                        collectionCards.forEach(card => {
                            card.addEventListener("click", function () {
                                selectCollection(this.dataset.collection);
                            });
                        });

                        // Klik tab collection di halaman detail
                        collectionTabs.forEach(tab => {
                            tab.addEventListener("click", function () {
                                selectCollection(this.dataset.collection);
                            });
                        });

                        // Kembali ke halaman daftar collection
                        backButton.addEventListener("click", function () {
                            collectionDetail.classList.add("d-none");
                            collectionHome.classList.remove("d-none");
                        });

                    });
                </script>
    </body>
</html>
