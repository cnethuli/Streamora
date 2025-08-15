<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.User, dao.UserDAO, dao.SubscriptionDAO, model.Subscription, dao.DBConnection, java.sql.Connection" %>
<%
    String role = (String) session.getAttribute("role");
    if (!"viewer".equals(role)) {
        response.sendRedirect("jsp/accessDenied.jsp");
        return;
    }
    User user = null;
    Subscription subscription = null;
    try {
        Connection conn = DBConnection.getConnection();
        UserDAO userDAO = new UserDAO(conn);
        String username = (String) session.getAttribute("username");
        if (username == null) {
            response.sendRedirect("login");
            return;
        }
        user = userDAO.getUserByUsername(username);
        if (user == null) {
            request.setAttribute("errorMessage", "User not found.");
            request.getRequestDispatcher("jsp/error.jsp").forward(request, response);
            return;
        }
        SubscriptionDAO subscriptionDAO = new SubscriptionDAO(conn);
        subscription = user.getSubscriptionId() != null ? subscriptionDAO.getSubscriptionById(user.getSubscriptionId()) : null;
    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("errorMessage", "Error fetching profile data: " + e.getMessage());
        request.getRequestDispatcher("jsp/error.jsp").forward(request, response);
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Profile</title>
<link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
<style>
    body {
        background: #0d0015;
        color: #fff;
        font-family: 'Orbitron', sans-serif;
        padding: 20px;
        margin: 0;
        position: relative;
        overflow-x: hidden;
        min-height: 100vh;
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
    h1 {
        color: #ff00ff;
        text-shadow: 0 0 10px #ff00ff;
        animation: glitch 1s linear infinite;
        text-align: center;
        z-index: 2;
        position: relative;
    }
    .profile-container {
        max-width: 500px;
        margin: 20px auto;
        background: rgba(42, 0, 51, 0.8);
        padding: 20px;
        border: 1px solid #ff00ff;
        border-radius: 5px;
        box-shadow: 0 0 15px #ff00ff;
        z-index: 2;
        position: relative;
    }
    p {
        color: #fff;
        margin: 10px 0;
        z-index: 2;
    }
    strong {
        color: #00ffff;
        text-shadow: 0 0 5px #00ffff;
    }
    form {
        margin-top: 20px;
        z-index: 2;
    }
    button {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        padding: 10px;
        width: 100%;
        border: none;
        border-radius: 3px;
        cursor: pointer;
        font-family: 'Orbitron', sans-serif;
        transition: all 0.3s;
        z-index: 2;
    }
    button:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    button.delete {
        background: linear-gradient(45deg, #ff4444, #ff0000);
        margin-top: 10px;
    }
    button.delete:hover {
        background: linear-gradient(45deg, #ff0000, #ff4444);
        box-shadow: 0 0 15px #ff4444;
    }
    a {
        color: #00ffff;
        text-decoration: none;
        text-shadow: 0 0 5px #00ffff;
        display: inline-block;
        margin-top: 20px;
        z-index: 2;
        transition: all 0.3s;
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
</head>
<body>
<jsp:include page="navbar.jsp" />

 <br> <br> <br> <br>

<h1>User Profile</h1>

<div class="profile-container">
    <p><strong>Username:</strong> <%= user.getUsername() %></p>
    <p><strong>Email:</strong> <%= user.getEmail() %></p>
    <p><strong>Subscription:</strong> <%= user.getSubscriptionPlan() != null ? user.getSubscriptionPlan() : "None" %></p>
    <p><strong>Role:</strong> <%= user.getRole() %></p>
    <p><strong>Joined:</strong> <%= user.getCreatedAt() %></p>

    <!-- Update Profile Button -->
    <form action="updateProfile" method="get">
        <button type="submit">Update Profile</button>
    </form>

    <!-- Delete Profile Button -->
    <form action="deleteProfile" method="post" onsubmit="return confirm('Are you sure you want to delete your account?');">
        <input type="hidden" name="username" value="<%= user.getUsername() %>"/>
        <button type="submit" class="delete">Delete Account</button>
    </form>
</div>

<a href="movielist">Back to Movies</a>

</body>
</html>