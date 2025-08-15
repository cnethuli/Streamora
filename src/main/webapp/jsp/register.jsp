<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
<style>
    body {
        background: #0d0015;
        color: #fff;
        font-family: 'Orbitron', sans-serif;
        padding: 20px;
        min-height: 100vh;
        display: flex;
        flex-direction: column;
        align-items: center;
        position: relative;
        overflow: hidden;
    }
    body::before {
        content: '';
        position: absolute;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background: url('https://www.transparenttextures.com/patterns/noisy-grid.png');
        opacity: 0.1;
        z-index: 1;
    }
    h2 {
        color: #ff00ff;
        text-shadow: 0 0 10px #ff00ff;
        animation: glitch 1s linear infinite;
        z-index: 2;
    }
    form {
        background: rgba(42, 0, 51, 0.8);
        padding: 20px;
        border-radius: 5px;
        border: 1px solid #ff00ff;
        box-shadow: 0 0 15px #ff00ff;
        z-index: 2;
        width: 400px;
    }
    label {
        color: #fff;
        margin-right: 10px;
        text-shadow: 0 0 5px #00ffff;
    }
    input[type="text"], input[type="password"], input[type="email"] {
        padding: 5px;
        margin-bottom: 10px;
        width: 100%;
        background: #1a001a;
        border: 1px solid #00ffff;
        color: #fff;
        border-radius: 3px;
    }
    input[type="submit"] {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        border: none;
        padding: 10px 20px;
        cursor: pointer;
        border-radius: 5px;
        transition: all 0.3s;
    }
    input[type="submit"]:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    p.error {
        color: #ff4444;
        text-shadow: 0 0 5px #ff4444;
        z-index: 2;
    }
    a {
        color: #00ffff;
        text-decoration: none;
        text-shadow: 0 0 5px #00ffff;
        z-index: 2;
        margin-top: 10px;
    }
    a:hover {
        color: #ff00ff;
        text-shadow: 0 0 10px #ff00ff;
        animation: glitch 0.3s linear;
    }
    @keyframes glitch {
        2%, 64% {
            transform: translate(2px, 0) skew(0deg);
        }
        4%, 60% {
            transform: translate(-2px, 0) skew(0deg);
        }
        62% {
            transform: translate(0, 0) skew(5deg);
        }
    }
</style>
<script>
    function validateForm() {
        const username = document.getElementById('username').value.trim();
        const password = document.getElementById('password').value.trim();
        const email = document.getElementById('email').value.trim();
        
        if (!username || !password || !email) {
            alert('All fields are required.');
            return false;
        }
        
        const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailPattern.test(email)) {
            alert('Please enter a valid email address.');
            return false;
        }
        
        if (password.length < 6) {
            alert('Password must be at least 6 characters long.');
            return false;
        }
        
        return true;
    }
</script>
</head>
<body>
<jsp:include page="navbar.jsp" />

 <br> <br> <br> <br>

<h2>Register</h2>
<% String error = (String) request.getAttribute("errorMessage");
   if (error != null) { %>
    <p class="error"><%= error %></p>
<% } %>
<form action="register" method="post" onsubmit="return validateForm()">
    <label for="username">Username: </label><input type="text" id="username" name="username" required><br><br>
    <label for="password">Password: </label><input type="password" id="password" name="password" required><br><br>
    <label for="email">Email: </label><input type="email" id="email" name="email" required><br><br>
    <input type="submit" value="Register">
</form>
<a href="login">Already have an account? Login</a>
</body>
</html>