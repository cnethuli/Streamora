<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    if (session == null || session.getAttribute("role") == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Movies</title>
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
        margin: 0 0 20px 0;
    }
    .search-form {
        margin-bottom: 20px;
        z-index: 2;
        position: relative;
        display: flex;
        gap: 10px;
        justify-content: center;
    }
    .search-form input[type="text"] {
        padding: 8px 15px;
        background: rgba(26, 0, 26, 0.8);
        border: 2px solid #00ffff;
        color: #fff;
        border-radius: 5px;
        font-family: 'Orbitron', sans-serif;
        font-size: 1em;
        width: 250px;
        box-shadow: 0 0 10px #00ffff;
        transition: all 0.3s;
    }
    .search-form input[type="text"]::placeholder {
        color: #00ffff;
        opacity: 0.7;
    }
    .search-form input[type="text"]:focus {
        border-color: #ff00ff;
        box-shadow: 0 0 15px #ff00ff;
        outline: none;
    }
    .search-form input[type="submit"] {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        border: none;
        padding: 8px 20px;
        border-radius: 5px;
        cursor: pointer;
        font-family: 'Orbitron', sans-serif;
        font-size: 1em;
        box-shadow: 0 0 10px #ff00ff;
        transition: all 0.3s;
    }
    .search-form input[type="submit"]:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    .genre-filter {
        margin-bottom: 20px;
        z-index: 2;
        position: relative;
        display: flex;
        gap: 10px;
        justify-content: center;
        flex-wrap: wrap;
    }
    .genre-filter input[type="submit"] {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        border: none;
        padding: 8px 15px;
        border-radius: 5px;
        cursor: pointer;
        font-family: 'Orbitron', sans-serif;
        font-size: 0.9em;
        box-shadow: 0 0 10px #ff00ff;
        transition: all 0.3s;
    }
    .genre-filter input[type="submit"]:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    .add-movie {
        position: absolute;
        top: 90px;
        right: 20px;
        z-index: 2;
    }
    .add-movie input[type="submit"] {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        border: none;
        padding: 8px 20px;
        border-radius: 5px;
        cursor: pointer;
        font-family: 'Orbitron', sans-serif;
        font-size: 1em;
        box-shadow: 0 0 10px #ff00ff;
        transition: all 0.3s;
    }
    .add-movie input[type="submit"]:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    .movie-grid {
        display: flex;
        flex-wrap: wrap;
        gap: 20px;
        z-index: 2;
        position: relative;
        justify-content: center;
    }
    .movie-box {
        background: rgba(42, 0, 51, 0.8);
        padding: 15px;
        border-radius: 5px;
        border: 1px solid #ff00ff;
        box-shadow: 0 0 15px #ff00ff;
        width: 200px;
        transition: all 0.3s;
    }
    .movie-box:hover {
        transform: translateY(-5px);
        box-shadow: 0 0 20px #00ffff, 0 0 40px #ff00ff;
    }
    .movie-box h2 {
        color: #fff;
        text-shadow: 0 0 5px #00ffff;
        font-size: 1.2em;
        margin: 0 0 10px;
    }
    .movie-box p {
        color: #00ffff;
        text-shadow: 0 0 5px #00ffff;
        font-size: 0.9em;
        margin: 5px 0;
    }
    .movie-box a, .movie-box input[type="submit"] {
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        color: #fff;
        padding: 5px 10px;
        text-decoration: none;
        border-radius: 3px;
        transition: all 0.3s;
        display: inline-block;
        margin: 5px 2px;
        border: none;
        cursor: pointer;
        font-family: 'Orbitron', sans-serif;
        font-size: 0.9em;
    }
    .movie-box a:hover, .movie-box input[type="submit"]:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff;
        animation: glitch 0.3s linear;
    }
    .no-movies {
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
<script>
    function confirmDelete() {
        return confirm('Are you sure you want to delete this movie?');
    }
</script>
</head>
<body>
    <jsp:include page="navbar.jsp" />
    <h1>Available Movies</h1>
    <form action="${pageContext.request.contextPath}/movies" method="get" class="search-form">
        <input type="text" name="query" placeholder="Search by title..." />
        <input type="submit" value="Search" />
    </form>
    <div class="genre-filter">
        <form action="${pageContext.request.contextPath}/movies" method="get">
            <input type="submit" name="genre" value="Action" />
            <input type="submit" name="genre" value="Comedy" />
            <input type="submit" name="genre" value="Drama" />
            <input type="submit" name="genre" value="Horror" />
            <input type="submit" name="genre" value="Romance" />
            <input type="submit" name="genre" value="All" />
        </form>
    </div>
    <c:if test="${sessionScope.role == 'contentManager'}">
        <div class="add-movie">
            <form action="${pageContext.request.contextPath}/addMovie" method="get">
                <input type="submit" value="Add New Movie" />
            </form>
        </div>
    </c:if>
    <div class="movie-grid">
        <c:choose>
            <c:when test="${not empty movieList}">
                <c:forEach var="movie" items="${movieList}">
                    <div class="movie-box">
                        <h2>${movie.title}</h2>
                        <p>${movie.description}</p>
                        <p><strong>Genre:</strong> ${movie.genre}</p>
                        <a href="${pageContext.request.contextPath}/movielist?id=${movie.id}">Watch Movie</a><br>
                        <c:if test="${sessionScope.role == 'contentManager'}">
                            <form action="${pageContext.request.contextPath}/editMovie" method="get" style="display:inline;">
                                <input type="hidden" name="id" value="${movie.id}" />
                                <input type="submit" value="Edit" />
                            </form>
                            <form action="${pageContext.request.contextPath}/deleteMovie" method="post" style="display:inline;" onsubmit="return confirmDelete()">
                                <input type="hidden" name="id" value="${movie.id}" />
                                <input type="submit" value="Delete" />
                            </form>
                        </c:if>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <p class="no-movies">No movies available.</p>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>