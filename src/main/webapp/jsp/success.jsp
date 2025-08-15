<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Payment Success</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
    <style>
        body {
            background: #0d0015;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            padding: 20px;
            margin: 0;
            position: relative;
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
            z-index: -1;
        }
        .container {
            max-width: 500px;
            margin: 20px auto;
            background: rgba(42, 0, 51, 0.8);
            padding: 20px;
            border: 1px solid #ff00ff;
            z-index: 2;
            position: relative;
            text-align: center;
        }
        h1 {
            color: #ff00ff;
            z-index: 2;
        }
        p {
            color: #fff;
            margin: 10px 0;
            z-index: 2;
        }
        strong {
            color: #00ffff;
            z-index: 2;
        }
        .button {
            background: linear-gradient(45deg, #ff00ff, #00ffff);
            color: #fff;
            padding: 10px 20px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
            font-family: 'Orbitron', sans-serif;
            z-index: 2;
            pointer-events: auto;
        }
    </style>
</head>
<body>

<jsp:include page="navbar.jsp" />

 <br> <br> <br> <br>

<div class="container">
    <h1>🎉 Payment Successful!</h1>
    <p>Thank you for subscribing to the <strong><%= request.getAttribute("subscriptionName") %></strong> plan.</p>
    <p>You now have access to all premium features.</p>
    
    <form action="${pageContext.request.contextPath}/movies" method="get">
        <button class="button" type="submit">Go to Movie List 🎬</button>
    </form>
</div>
</body>
</html>