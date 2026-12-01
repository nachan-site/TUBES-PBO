<%-- 
    Document   : category
    Created on : 1 Dec 2026, 19.58.42
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Category - Furnify</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Lora:wght@600;700&family=Nunito:wght@400;500;600&display=swap"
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
            <jsp:param name="activePage" value="collection"/>
        </jsp:include>
        
        <div class="page-layout sidebar-hidden" id="pageLayout">
            <jsp:include page="/WEB-INF/views/components/sidebar.jsp" />
            
            
            <%--isi konten di dalam main--%>
            <main class="main-content">
               <h1 class="greeting">                   
                   Welcome to <i>Category page</i>!
               </h1> 
            </main>
        </div>
    </body>
</html>
