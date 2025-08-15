<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Streamora</title>
<link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@400;700&display=swap" rel="stylesheet">
<style>
    body {
        margin: 0;
        padding: 0;
        font-family: 'Orbitron', sans-serif;
        background: #0d0015;
        color: #fff;
        height: 100vh;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        overflow: hidden;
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
        z-index: 1;
    }
    h1 {
        font-size: 4em;
        color: #ff00ff;
        text-shadow: 0 0 10px #ff00ff, 0 0 20px #ff00ff;
        animation: glitch 1s linear infinite;
        z-index: 2;
    }
    p {
        font-size: 1.2em;
        color: #00ffff;
        text-shadow: 0 0 5px #00ffff;
        z-index: 2;
        margin-bottom: 40px;
    }
    .button {
        display: inline-block;
        padding: 15px 30px;
        margin: 10px;
        font-size: 1.2em;
        color: #fff;
        background: linear-gradient(45deg, #ff00ff, #00ffff);
        border: 2px solid #ff00ff;
        border-radius: 5px;
        text-decoration: none;
        transition: all 0.3s;
        z-index: 2;
        position: relative;
    }
    .button:hover {
        background: linear-gradient(45deg, #00ffff, #ff00ff);
        box-shadow: 0 0 15px #00ffff, 0 0 30px #ff00ff;
        transform: translateY(-3px);
        animation: glitch 0.3s linear;
    }
    .icons {
        display: flex;
        justify-content: center;
        margin-bottom: 20px;
        z-index: 2;
    }
    .icons span {
        font-size: 2em;
        margin: 0 10px;
        color: #00ffff;
        text-shadow: 0 0 5px #00ffff;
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
    <jsp:include page="jsp/navbar.jsp" />
    <div class="icons">
        <span>🎬</span>
        <span>📺</span>
    </div>
    <h1>Streamora</h1>
    <p>Your gateway to endless entertainment in the digital age</p>
    
    
    

     
    
    
    
    
    
    <a href="${pageContext.request.contextPath}/movies" class="button">Movies</a>
    <a href="${pageContext.request.contextPath}/series" class="button">TV Series</a>
    
    
    
</body>
</html>