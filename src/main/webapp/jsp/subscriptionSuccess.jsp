<%@ page session="true" %>
<%@ page import="model.Subscription" %>
<%
    Subscription selected = (Subscription) session.getAttribute("activeSubscription");
    if (selected == null) {
        response.sendRedirect("subscribe");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Subscription Success</title>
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
        }
        h1 {
            color: #ff00ff;
            text-align: center;
            z-index: 2;
        }
        h2 {
            color: #00ffff;
            margin: 15px 0 10px;
            z-index: 2;
        }
        p {
            color: #fff;
            margin: 10px 0;
            z-index: 2;
        }
        .card-form {
            background: rgba(26, 0, 26, 0.8);
            padding: 15px;
            border: 1px solid #00ffff;
            z-index: 2;
        }
        form {
            z-index: 2;
        }
        input[type="text"], input[type="number"] {
            width: 100%;
            padding: 8px;
            margin: 5px 0;
            background: rgba(26, 0, 26, 0.8);
            border: 1px solid #00ffff;
            color: #fff;
            font-family: 'Orbitron', sans-serif;
            z-index: 2;
            cursor: text;
            box-sizing: border-box;
        }
        input[type="submit"] {
            background: linear-gradient(45deg, #ff00ff, #00ffff);
            color: #fff;
            padding: 10px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
            font-family: 'Orbitron', sans-serif;
            width: 100%;
            margin-top: 10px;
            z-index: 2;
            pointer-events: auto;
        }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />

 <br> <br> <br> <br>

<div class="container">
    <h1>✅ You've selected: <%= selected.getPlanName() %></h1>
    <p>Price: LKR <%= selected.getPrice() %></p>

    <div class="card-form">
        <h2>Enter Card Details</h2>
        <form action="<%= request.getContextPath() %>/payment" method="post">
		
            <input type="hidden" name="subscriptionId" value="<%= selected.getId() %>"/>
            <input type="text" name="cardNumber" placeholder="Card Number" required>
            <input type="text" name="expiry" placeholder="Expiry Date (MM/YY)" required>
            <input type="text" name="cvv" placeholder="CVV" required>
            <input type="submit" value="Confirm Payment">
        </form>
    </div>
</div>
</body>
	
	
</html>