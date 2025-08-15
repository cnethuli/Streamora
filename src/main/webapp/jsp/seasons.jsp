<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Season" %>


<%
    List<Season> seasonList = (List<Season>) request.getAttribute("seasonList");
    int seriesId = (int) request.getAttribute("seriesId");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Seasons</title>
    <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
    <style>
        body {
            background: #0d0015;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            margin: 30px;
            position: relative;
            overflow-x: hidden;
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
            z-index: 2;
            position: relative;
        }
        .season-container {
            margin-bottom: 20px;
            background: rgba(42, 0, 51, 0.8);
            padding: 15px;
            border-radius: 5px;
            border: 1px solid #ff00ff;
            box-shadow: 0 0 15px #ff00ff;
            z-index: 2;
            position: relative;
            transition: all 0.3s;
        }
        .season-container:hover {
            transform: translateY(-5px);
            box-shadow: 0 0 20px #00ffff, 0 0 40px #ff00ff;
        }
        h3 {
            color: #fff;
            text-shadow: 0 0 5px #00ffff;
        }
        .button-link {
            background: linear-gradient(45deg, #ff00ff, #00ffff);
            color: #fff;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 5px;
            transition: all 0.3s;
            display: inline-block;
        }
        .button-link:hover {
            background: linear-gradient(45deg, #00ffff, #ff00ff);
            box-shadow: 0 0 15px #00ffff;
            animation: glitch 0.3s linear;
        }
        hr {
            border: none;
            height: 1px;
            background: linear-gradient(90deg, #ff00ff, #00ffff);
            margin: 20px 0;
        }
        p {
            color: #00ffff;
            text-shadow: 0 0 5px #00ffff;
            z-index: 2;
            position: relative;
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

 <br> <br> <br>

    <h1>Seasons</h1>
    <% if (seasonList != null && !seasonList.isEmpty()) { %>
        <% for (Season season : seasonList) { %>
            <div class="season-container">
                <h3>Season <%= season.getSeasonNumber() %></h3>
                <a href="episodes?seasonId=<%= season.getId() %>" class="button-link">View Episodes</a>
            </div>
            <hr/>
        <% } %>
    <% } else { %>
        <p>No seasons available for this series.</p>
    <% } %>
</body>
</html>