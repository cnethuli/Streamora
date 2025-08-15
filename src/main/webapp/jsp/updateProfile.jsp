<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.User, dao.UserDAO, dao.DBConnection, java.sql.Connection" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    User user = null;
    try (Connection conn = DBConnection.getConnection()) {
        UserDAO userDAO = new UserDAO(conn);
        user = userDAO.getUserByUsername(username);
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
    <title>Update Profile</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
    <style>
        body {
            background: #0d0015;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            padding: 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
            min-height: 100vh;
        }
        .update-container {
            background: rgba(42, 0, 51, 0.8);
            padding: 25px;
            border: 1px solid #00ffff;
            box-shadow: 0 0 10px #00ffff;
            border-radius: 8px;
            width: 400px;
        }
        label, input {
            display: block;
            width: 100%;
            margin: 10px 0;
        }
        input {
            padding: 8px;
            background: #1e0033;
            border: 1px solid #00ffff;
            color: #00ffff;
        }
        button {
            background: #00ffff;
            color: #000;
            padding: 10px;
            width: 100%;
            margin-top: 20px;
            border: none;
            cursor: pointer;
            font-weight: bold;
        }
        button:hover {
            background: #ff00ff;
            color: #fff;
            box-shadow: 0 0 10px #ff00ff;
        }
        a {
            color: #00ffff;
            text-decoration: none;
            margin-top: 20px;
            display: block;
            text-align: center;
        }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />

 <br> <br> <br> <br>

    <h1>Update Profile</h1>
    <div class="update-container">
        <form action="updateProfile" method="post">
            <input type="hidden" name="username" value="<%= user.getUsername() %>"/>

            <label for="email">New Email:</label>
            <input type="email" name="email" id="email" value="<%= user.getEmail() %>" required/>

            <label for="password">New Password:</label>
            <input type="password" name="password" id="password" required/>

            <button type="submit">Update</button>
        </form>
        <a href="profile">Cancel</a>
    </div>
</body>
</html>
