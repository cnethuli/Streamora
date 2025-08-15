<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div style="width: 100%; background: rgba(13, 0, 21, 0.8); padding: 10px 0; position: fixed; top: 0; z-index: 10; box-shadow: 0 0 15px #ff00ff;">
    <div style="display: flex; justify-content: center; align-items: center; gap: 20px;">
        <a href="${pageContext.request.contextPath}/" class="nav-button" style="text-decoration: none;">Home</a>
        <a href="${pageContext.request.contextPath}/movies" class="nav-button" style="text-decoration: none;">Movies</a>
        <a href="${pageContext.request.contextPath}/series" class="nav-button" style="text-decoration: none;">TV Series</a>
        <c:choose>
            <c:when test="${empty sessionScope.role}">
                <a href="${pageContext.request.contextPath}/login" class="nav-button" style="text-decoration: none;">Login</a>
                <a href="${pageContext.request.contextPath}/register" class="nav-button" style="text-decoration: none;">Register</a>
            </c:when>
            <c:otherwise>
                <c:if test="${sessionScope.role == 'viewer'}">
                    <a href="${pageContext.request.contextPath}/profile" class="nav-button" style="text-decoration: none;">Profile</a>
                    <a href="${pageContext.request.contextPath}/subscribe" class="nav-button" style="text-decoration: none;">Subscription</a>
                </c:if>
                <c:if test="${sessionScope.role == 'admin'}">
                    <a href="${pageContext.request.contextPath}/adminUserDashboard" class="nav-button" style="text-decoration: none;">Dashboard</a>
                </c:if>
                <a href="${pageContext.request.contextPath}/logout" class="nav-button" style="text-decoration: none;">Logout</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>
<style>
    body {
        padding-top: 70px;
    }
    .nav-button {
        display: inline-block;
        padding: 10px 20px;
        font-family: 'Orbitron', sans-serif;
        font-size: 1.1em;
        color: #fff;
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        border: 2px solid #ff00ff;
        border-radius: 5px;
        transition: all 0.3s;
        text-transform: uppercase;
    }
    .nav-button:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff, 0 0 30px #ff00ff;
        transform: translateY(-3px);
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