<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Orders" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Placed!</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <style>
        body, html {
            height: 100%;
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #e53935, #e35d5b);
            overflow: hidden;
        }

        .thankyou-card {
            background: #ffffff;
            padding: 45px;
            border-radius: 16px;
            text-align: center;
            width: 420px;
            box-shadow: 0 12px 30px rgba(0,0,0,0.2);
            animation: fadeIn 0.8s ease-in-out;
            position: relative;
            z-index: 2;
        }

        .thankyou-card h1 {
            font-size: 42px;
            color: #e53935;
            margin-bottom: 15px;
            font-weight: 700;
        }

        .thankyou-card p {
            font-size: 16px;
            color: #555;
            margin-bottom: 10px;
        }

        .order-details {
            margin-top: 15px;
            font-size: 15px;
            color: #333;
        }

        .btn-home {
            margin-top: 25px;
            padding: 12px 32px;
            font-size: 16px;
            background: #e53935;
            color: #fff;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            transition: 0.3s;
            display: inline-block;
        }

        .btn-home:hover {
            background: #c62828;
            color: #fff;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        /* 🛵 SCOOTY ANIMATION */
        .scooty {
            position: absolute;
            bottom: 20%;
            left: -200px;
            width: 180px;
            animation: rideScooty 4s ease-out forwards;
            z-index: 1;
        }

        @keyframes rideScooty {
            0% { left: -200px; opacity: 1; }
            70% { left: 50%; opacity: 1; }
            100% { left: 110%; opacity: 0; }
        }
    </style>
</head>
<body>

<!-- 🛵 SCOOTY IMAGE -->
<img src="images/scooty.png" class="scooty" alt="Delivery Scooty">

<div class="thankyou-card">
    <h1>Thank You! 🎉</h1>
    <p>Your order has been placed successfully.</p>

    <%
        Orders order = (Orders) session.getAttribute("order");
        if(order != null) {
    %>
        <div class="order-details">
            <p><strong>Order ID:</strong> <%= order.getOrderId() %></p>
            <p><strong>Total Amount:</strong> ₹ <%= order.getTotalAmount() %></p>
        </div>
    <%
        }
    %>

    <a href="restaurantServlet" class="btn-home">Back to Home</a>
</div>

</body>
</html>
