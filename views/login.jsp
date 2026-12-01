<%-- 
    Document   : login
    Created on : 30 Nov 2026, 20.57.19
    Author     : Inayah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page- Furnify</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Lora:wght@600;700&family=Nunito:wght@400;500;600&display=swap"
              rel="stylesheet">
        
        <link 
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" 
            rel="stylesheet" 
            integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" 
            crossorigin="anonymous">
        
        <link rel="stylesheet"
              href="http://localhost:8080/FurnifyV1/css/style.css">
    </head>
    
    <body>
        <div class="login-container">

            <div class="login-card">

                <h2>Login</h2>

                <form action="LoginServlet" method="POST">

                    <label for="email">Username or Email</label>
                    <input type="text"
                           id="email"
                           name="email"
                           class="form-control"
                           required>

                    <label for="password">Password</label>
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

                    <button type="submit" class="btn-login">
                        Log In
                    </button>

                </form>

            </div>

        </div>

                    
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
        </script>
        <script>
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
