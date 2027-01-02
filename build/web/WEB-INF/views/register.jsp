<%-- 
    Document   : register
    Created on : 30 Dec 2026, 03.23.21
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register - Furnify</title>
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
              href="http://localhost:8080/FurnifyV1/css/style.css?">
    </head>
    <body>
        <main class="auth-page">
            <div class="auth-shell">
                <section class="auth-left">
                    <h1 class="auth-brand">Furnify</h1>

                    <div class="auth-card login-card">
                        <h2>Sign up</h2>

                        <form action="${pageContext.request.contextPath}/register" method="POST">                                                       
                            <label for="name">Name</label>
                            <input type="text"
                                   id="name"
                                   name="name"
                                   value="${name}"
                                   class="form-control"
                                   required>
                            
                            <label for="address">Address</label>                           
                            <input type="text"
                                   id="address"
                                   name="address"
                                   class="form-control"
                                   required>
                            
                            <label for="email">Email</label>
                            <input type="email"
                                   id="email"
                                   name="email"
                                   value="${email}"
                                   class="form-control"
                                   required>

                            <label for="password">Create Password</label>
                            <div class="password-container">
                                <input type="password"
                                       id="password"
                                       name="password"
                                       class="form-control"
                                       required>

                                <button type="button"
                                        class="toggle-password"
                                        onclick="togglePassword()">
                                    <span id="eyeIcon">Show</span>
                                </button>
                            </div>
                            
                            <% if (request.getAttribute("error") != null) { %>
                                <div id="loginError" class="login-error">
                                    <%= request.getAttribute("error") %>
                                </div>
                            <% } %>

                            <button type="submit" class="btn-auth">
                                Sign Up
                            </button>
                        </form>
                    </div>

                    <p class="auth-switch">
                        Have an account?
                        <a href="${pageContext.request.contextPath}/login">click here</a>
                        to Log In
                    </p>
                </section>

                <section class="auth-right">
                    <div class="auth-preview-card">
                        <img src="${pageContext.request.contextPath}/images/furniture/register.png"
                             alt="Furnify preview"
                             class="auth-preview-img">
                    </div>
                </section>
            </div>
        </main>
                    
        <script>
            // Ambil elemen error
            const errorMessage = document.getElementById("loginError");

            // Ambil semua input dalam form
            const inputs = document.querySelectorAll(".login-card input");

            // Hilangkan pesan error ketika user memilih input
            inputs.forEach(input => {
                input.addEventListener("focus", function() {
                    if (errorMessage) {
                        errorMessage.style.display = "none";
                    }
                });
            });
            
            // Hilangkan error ketika halaman dibuka kembali melalui tombol Back
            window.addEventListener("pageshow", function(event) {
                if (event.persisted && errorMessage) {
                    errorMessage.style.display = "none";
                }
            });
        
            function togglePassword() {
                const passwordInput = document.getElementById("password");
                const eyeIcon = document.getElementById("eyeIcon");

                if (passwordInput.type === "password") {
                    passwordInput.type = "text";
                    eyeIcon.textContent = "Hide";
                } else {
                    passwordInput.type = "password";
                    eyeIcon.textContent = "Show";
                }
            }
        </script>
    </body>
</html>
