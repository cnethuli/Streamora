<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin User Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
    <style>
        body {
            background: #0d0015;
            color: #e0e0e0;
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
            color: #ff33ff;
            text-align: center;
            z-index: 1;
        }
        h2 {
            color: #33ffff;
            text-align: center;
            z-index: 1;
        }
        table {
            width: 100%;
            max-width: 800px;
            margin: 20px auto;
            background: rgba(42, 0, 51, 0.8);
            border: 1px solid #ff33ff;
            border-collapse: collapse;
            z-index: 1;
            position: relative;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #33ffff;
            color: #33ffff;
        }
        th {
            background: rgba(26, 0, 26, 0.9);
            color: #e0e0e0;
        }
        a.button, button {
            background: linear-gradient(45deg, #ff33ff, #33ffff);
            color: #e0e0e0;
            padding: 8px 16px;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            text-decoration: none;
            font-family: 'Orbitron', sans-serif;
            z-index: 20;
            pointer-events: auto;
            display: inline-block;
            margin: 5px;
            position: relative;
        }
        a.button:hover, button:hover {
            background: linear-gradient(45deg, #33ffff, #ff33ff);
        }
        .error {
            color: #ff6666;
            text-align: center;
            z-index: 1;
            margin: 10px 0;
        }
        .actions {
            display: flex;
            gap: 10px;
            z-index: 20;
            pointer-events: auto;
            position: relative;
        }
        .button-container {
            text-align: center;
            z-index: 20;
            pointer-events: auto;
        }
        @media (max-width: 600px) {
            th, td {
                display: block;
                text-align: center;
                padding: 8px;
            }
            th {
                display: none;
            }
            td::before {
                content: attr(data-label);
                display: block;
                color: #ff33ff;
                font-weight: bold;
            }
            .actions {
                justify-content: center;
            }
        }
    </style>
</head>
<body>

	<jsp:include page="navbar.jsp" />
	
	<br><br><br>


    <h1>Admin User Dashboard</h1>

    <c:if test="${not empty errorMessage}">
        <p class="error" role="alert">${errorMessage}</p>
    </c:if>

    <c:if test="${empty sessionScope.role or sessionScope.role != 'admin'}">
        <p class="error" role="alert">Please log in as an admin.</p>
        <div class="button-container">
            <a class="button" href="${pageContext.request.contextPath}/login" aria-label="Log in">Log In</a>
        </div>
    </c:if>

    <c:if test="${not empty sessionScope.role and sessionScope.role == 'admin'}">
        <h2>Manage Users</h2>
        <table role="grid">
            <thead>
                <tr>
                    <th scope="col">ID</th>
                    <th scope="col">Username</th>
                    <th scope="col">Email</th>
                    <th scope="col">Role</th>
                    <th scope="col">Subscription</th>
                    <th scope="col">Created At</th>
                    <th scope="col">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td data-label="ID">${user.id}</td>
                        <td data-label="Username"><c:out value="${user.username}"/></td>
                        <td data-label="Email">${user.email}</td>
                        <td data-label="Role">${user.role}</td>
                        <td data-label="Subscription">${user.subscriptionPlan != null ? user.subscriptionPlan : 'None'}</td>
                        <td data-label="Created At"><fmt:formatDate value="${user.createdAt}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                        <td data-label="Actions" class="actions">
                            <a class="button" href="${pageContext.request.contextPath}/adminEditUser?id=${user.id}" aria-label="Edit user ${user.username}">Edit</a>
                            <c:if test="${user.role != 'admin'}">
                                <form action="${pageContext.request.contextPath}/adminDeleteUser" method="post" style="display: inline;">
                                    <input type="hidden" name="id" value="${user.id}">
                                    <button type="submit" aria-label="Delete user ${user.username}">Delete</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <div class="button-container">
            <a class="button" href="${pageContext.request.contextPath}/adminAddUser" aria-label="Add new user">Add New User</a>
            <a class="button" href="${pageContext.request.contextPath}/login" aria-label="Log out">Logout</a>
        </div>
    </c:if>
</body>
</html>