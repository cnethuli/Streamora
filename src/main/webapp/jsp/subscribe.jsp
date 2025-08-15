<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Choose Subscription</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
</head>
<body style="background: #0d0015; color: #fff; font-family: 'Orbitron', sans-serif; padding: 20px; margin: 0; position: relative;">
    
    <jsp:include page="navbar.jsp" />
    
     <br> <br> <br> <br>
    
    <div style="content: ''; position: absolute; top: 0; left: 0; width: 100%; height: 100%; background: url('https://www.transparenttextures.com/patterns/noisy-grid.png'); opacity: 0.1; z-index: -1;"></div>
    <h1 style="color: #ff00ff; text-align: center; z-index: 1;">Choose Subscription</h1>

    <c:if test="${not empty error}">
        <p style="color: #ff4444; text-align: center; z-index: 1; margin: 10px 0;"><c:out value="${error}"/></p>
    </c:if>

    <div style="max-width: 800px; margin: 20px auto; z-index: 2; position: relative;">
        <c:choose>
            <c:when test="${not empty subscriptions}">
                <c:forEach var="subscription" items="${subscriptions}">
                    <div style="background: rgba(42, 0, 51, 0.8); padding: 15px; margin: 10px 0; border: 1px solid #ff00ff; z-index: 2;">
                        <h3 style="color: #00ffff; margin: 0 0 10px 0;"><c:out value="${subscription.planName}"/></h3>
                        <p style="color: #fff; margin: 5px 0;">Price: $<c:out value="${subscription.price}"/></p>
                        <p style="color: #fff; margin: 5px 0;">Duration: <c:out value="${subscription.durationMonths}"/> month(s)</p>
                        <p style="color: #fff; margin: 5px 0;"><c:out value="${subscription.description}"/></p>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <p style="color: #ff4444; text-align: center; z-index: 1;">No subscriptions available.</p>
            </c:otherwise>
        </c:choose>
    </div>

    <form action="${pageContext.request.contextPath}/subscribe" method="post" style="max-width: 500px; margin: 20px auto; background: rgba(42, 0, 51, 0.8); padding: 20px; border: 1px solid #ff00ff; z-index: 2; position: relative;">
        <label for="subscriptionId" style="color: #00ffff; display: block; margin: 10px 0 5px; z-index: 2;">Select Subscription:</label>
        <select id="subscriptionId" name="subscriptionId" required style="display: block; width: 100%; padding: 8px; background: rgba(26, 0, 26, 0.8); border: 1px solid #00ffff; color: #fff; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; cursor: pointer; pointer-events: auto; box-sizing: border-box;">
            <option value="">Select a plan</option>
            <c:forEach var="subscription" items="${subscriptions}">
                <option value="${subscription.id}"><c:out value="${subscription.planName}"/></option>
            </c:forEach>
        </select>
        <input type="submit" value="Choose Plan" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 10px; border: none; border-radius: 3px; cursor: pointer; font-family: 'Orbitron', sans-serif; margin-top: 10px; z-index: 2; position: relative; pointer-events: auto; width: 100%;">
    </form>

    <div style="text-align: center; z-index: 2;">
        <a href="${pageContext.request.contextPath}/viewerSubscriptions" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; margin: 10px 0; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Manage Subscription</a>
        <a href="${pageContext.request.contextPath}/movies" style="background: linear-gradient(45deg, #ff00ff, #00ffff); color: #fff; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; margin: 10px 0; font-family: 'Orbitron', sans-serif; z-index: 2; position: relative; pointer-events: auto;">Back to Movies</a>
    </div>
</body>
</html>