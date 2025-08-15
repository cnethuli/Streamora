<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Episode" %>



<%
    List<Episode> episodeList = (List<Episode>) request.getAttribute("episodeList");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Episodes</title>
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
            text-align: center;
            z-index: 2;
            position: relative;
        }
        .episode-container {
            background: rgba(42, 0, 51, 0.8);
            padding: 20px;
            margin-bottom: 30px;
            border-radius: 10px;
            border: 1px solid #ff00ff;
            box-shadow: 0 0 15px #ff00ff;
            z-index: 2;
            position: relative;
        }
        h3 {
            color: #fff;
            margin-top: 0;
            text-shadow: 0 0 5px #00ffff;
        }
        video {
            max-width: 100%;
            border-radius: 8px;
            margin-top: 10px;
            border: 1px solid #00ffff;
            box-shadow: 0 0 10px #00ffff;
        }
        .no-episodes {
            text-align: center;
            color: #00ffff;
            text-shadow: 0 0 5px #00ffff;
            z-index: 2;
            position: relative;
        }
        hr {
            border: none;
            height: 1px;
            background: linear-gradient(90deg, #ff00ff, #00ffff);
            margin-top: 30px;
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
	
	 <br> <br> 

    <h1>Episodes</h1>
    <% if (episodeList != null && !episodeList.isEmpty()) { %>
        <% for (Episode episode : episodeList) { %>
            <div class="episode-container">
                <h3>Episode <%= episode.getEpisodeNumber() %>: <%= episode.getTitle() %></h3>
                <video controls>
                    <source src="<%= episode.getVideoUrl() %>" type="video/mp4">
                    Your browser does not support the video tag.
                </video>
            </div>
        <% } %>
    <% } else { %>
        <p class="no-episodes">No episodes found for this season.</p>
    <% } %>
</body>
</html>