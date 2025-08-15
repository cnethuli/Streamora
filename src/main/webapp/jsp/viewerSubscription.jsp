<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Subscription</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
</head>
<body style="background: #0d0015; color: #fff; font-family: 'Orbitron', sans-serif; padding: 20px; margin: 0; position: relative;">
  
  <jsp:include page="navbar.jsp" />
  
  <br> <br> <br>  <br>
  
    <div style="content: ''; position: absolute; top: 0; left: 0; width: 100%; height: 100%; background: url('https://www.transparenttextures.com/patterns/noisy-grid.png'); opacity: 0.1; z-index: -1;"></div>
    <h1 style="color: #ff00ff; text-align: center; z-index: 1;">Manage Subscription</h1>

    <c:if test="${not empty errorMessage}">
        <p style="color: #ff4444; text-align: center; z-index: 1; margin: 10px 0;"><c:out value="${errorMessage}"/></p>
    </c:if>

    <c:if test="${empty sessionScope.role or sessionScope.role != 'viewer'}">
        <p style="color: #ff4444; text-align: center; z-index: 1;">Please log in as a viewer.</p>
        <div style="text-align: center; z-index: 2;">
            <a href="${pageContext.request.contextPath}/login" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; margin: 10px 0; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Log In</a>
        </div>
    </c:if>

    <c:if test="${not empty sessionScope.role and sessionScope.role == 'viewer'}">
        <div style="max-width: 800px; margin: 20px auto; background: rgba(42, 0, 51, 0.8); padding: 20px; border: 1px solid #ff00ff; z-index: 2; position: relative;">
            <h2 style="color: #00ffff; z-index: 2;">Current Subscription</h2>
            <c:if test="${not empty currentSubscription}">
                <p style="color: #fff; z-index: 2;">Plan: <c:out value="${currentSubscription.planName}"/></p>
                <p style="color: #fff; z-index: 2;">Price: $<c:out value="${currentSubscription.price}"/></p>
                <p style="color: #fff; z-index: 2;">Duration: <c:out value="${currentSubscription.durationMonths}"/> month(s)</p>
                <p style="color: #fff; z-index: 2;">Description: <c:out value="${currentSubscription.description}"/></p>
                <a href="${pageContext.request.contextPath}/viewerEditSubscription" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin: 5px; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Change Plan</a>
                <a href="${pageContext.request.contextPath}/viewerDeleteSubscription" onclick="return confirm('Are you sure you want to unsubscribe from ${currentSubscription.planName}?')" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin: 5px; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Unsubscribe</a>
            </c:if>
            <c:if test="${empty currentSubscription}">
                <p style="color: #ff4444; z-index: 2;">No active subscription.</p>
                <a href="${pageContext.request.contextPath}/subscribe" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin: 5px; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Choose a Plan</a>
            </c:if>
        </div>

        <div style="max-width: 800px; margin: 20px auto; background: rgba(42, 0, 51, 0.8); padding: 20px; border: 1px solid #ff00ff; z-index: 2; position: relative;">
            <h2 style="color: #00ffff; z-index: 2;">Available Plans</h2>
            <c:if test="${not empty subscriptions}">
                <c:forEach var="subscription" items="${subscriptions}">
                    <div style="background: rgba(26, 0, 26, 0.8); padding: 10px; margin: 5px 0; border: 1px solid #00ffff; z-index: 2;">
                        <h3 style="color: #00ffff; margin: 0 0 5px 0;"><c:out value="${subscription.planName}"/></h3>
                        <p style="color: #fff; margin: 5px 0;">Price: $<c:out value="${subscription.price}"/></p>
                        <p style="color: #fff; margin: 5px 0;">Duration: <c:out value="${subscription.durationMonths}"/> month(s)</p>
                        <p style="color: #fff; margin: 5px 0;"><c:out value="${subscription.description}"/></p>
                    </div>
                </c:forEach>
            </c:if>
            <c:if test="${empty subscriptions}">
                <p style="color: #ff4444; z-index: 2;">No plans available.</p>
            </c:if>
        </div>

        <div style="text-align: center; z-index: 2;">
            <a href="${pageContext.request.contextPath}/subscribe" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; margin: 10px 0; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Choose Subscription</a>
            <a href="${pageContext.request.contextPath}/movies" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; margin: 10px 0; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Back to Movies</a>
        </div>
    </c:if>
</body>
</html>