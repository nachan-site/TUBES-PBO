<%-- 
    Document   : index
    Created on : 30 Nov 2026, 20.48.11
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="id">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Preview - Furnify</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Averia+Sans+Libre:ital,wght@0,300;0,400;0,700;1,300;1,400;1,700&family=Nunito:wght@400;500;600;700&display=swap"
            rel="stylesheet">
        
        <link 
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" 
            rel="stylesheet" 
            integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" 
            crossorigin="anonymous">
        
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/style.css?v=2">
    </head>
    <body>
        <main class="auth-page">
            <div class="auth-shell">
                <section class="auth-left">
                    <h1 class="auth-brand">Furnify</h1>
                    <div class="auth-landing">
                        <a href="${pageContext.request.contextPath}/login" 
                           class="btn-auth"
                           style="max-width: 240px; margin-top: 0;">
                            Sign Up or Log In
                        </a>
                    </div>
                </section>

                <section class="auth-right">
                    <div class="auth-preview-card">
                        <img src="${pageContext.request.contextPath}/images/furniture/preview.png"
                             alt="Furnify preview"
                             class="auth-preview-img">
                    </div>
                </section>
            </div>
        </main>
    </body>
</html>