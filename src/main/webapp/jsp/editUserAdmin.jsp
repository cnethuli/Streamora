<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit User</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
    <style>
        body {
            background: #0d0015;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            padding: 20px;
            margin: 0;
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
            z-index: -1; /* Behind all content */
        }
        h1 {
            color: #ff00ff;
            text-align: center;
            z-index: 1;
        }
        form {
            max-width: 500px;
            margin: 20px auto;
            background: rgba(42, 0, 51, 0.8);
            padding: 20px;
            border: 1px solid #ff00ff;
            z-index: 2;
            position: relative;
        }
        label {
            color: #00ffff;
            display: block;
            margin: 10px 0 5px;
            z-index: 2;
        }
        input[type="text"], select {
            display: block;
            width: 100%;
            padding: 8px;
            background: rgba(26, 0, 26, 0.8);
            border: 1px solid #00ffff;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            z-index: 2;
            position: relative;
            cursor: text;
            pointer-events: auto;
            box-sizing: border-box;
        }
        input[type="submit"] {
            background: linear-gradient(45deg, #ff00ff, #00ffff);
            color: #fff;
            padding: 10px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
            font-family: 'Orbitron', sans-serif;
            margin-top: 10px;
            z-index: 2;
            position: relative;
            pointer-events: auto;
            width: 100%;
        }
        input[type="submit"]:hover {
            background: linear-gradient(45deg, #00ffff, #ff00ff);
        }
        .error {
            color: #ff4444;
            text-align: center;
            z-index: 1;
            margin: 10px 0;
        }
        a {
            background: linear-gradient(45deg, #ff00ff, #00ffff);
            color: #fff;
            padding: 5px 10px;
            text-decoration: none;
            border-radius: 3px;
            display: inline-block;
            margin: 10px 0;
            font-family: 'Orbitron', sans-serif;
            z-index: 2;
            position: relative;
            pointer-events: auto;
        }
        a:hover {
            background: linear-gradient(45deg, #00ffff, #ff00ff);
        }
    </style>
</head>
<body>

<jsp:include page="navbar.jsp" />

<br><br><br><br>

    <h1>Edit User</h1>

    <c:if test="${not empty errorMessage}">
        <p class="error"><c:out value="${errorMessage}"/></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/adminEditUser" method="post">
        <input type="hidden" name="id" value="${user.id}">
        <label for="username">Username</label>
        <input type="text" id="username" name="username" value="<c:out value='${user.username}'/>" required>

        <label for="email">Email</label>
        <input type="text" id="email" name="email" value="<c:out value='${user.email}'/>" required>

        <label for="role">Role</label>
        <select id="role" name="role" required>
            <option value="viewer" ${user.role == 'viewer' ? 'selected' : ''}>Viewer</option>
            <option value="contentManager" ${user.role == 'contentManager' ? 'selected' : ''}>Content Manager</option>
            <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>Admin</option>
        </select>

        <input type="submit" value="Update User">
    </form>

    <a href="${pageContext.request.contextPath}/adminUserDashboard">Back to Dashboard</a>
</body>
</html>