<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Movie" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Movie Details</title>
<link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
<style>
    body {
        background: #0d0015;
        color: #fff;
        font-family: 'Orbitron', sans-serif;
        padding: 20px;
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
    h2 {
        color: #fff;
        text-shadow: 0 0 5px #00ffff;
        z-index: 2;
        position: relative;
    }
    p {
        color: #00ffff;
        text-shadow: 0 0 5px #00ffff;
        z-index: 2;
        position: relative;
    }
    video {
        max-width: 100%;
        border-radius: 8px;
        border: 1px solid #00ffff;
        box-shadow: 0 0 10px #00ffff;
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
	
	<br><br> <br>

<h1>Movie Details</h1>
<% Movie movie = (Movie) request.getAttribute("movie");
   if (movie != null) { %>
    <h2><%= movie.getTitle() %></h2>
    <p><%= movie.getDescription() %></p>
    <video controls>
        <source src="<%= movie.getVideoUrl() %>" type="video/mp4">
        Your browser does not support the video tag.
    </video>
<% } else { %>
    <p>Movie not found.</p>
<% } %>
</body>
</html>