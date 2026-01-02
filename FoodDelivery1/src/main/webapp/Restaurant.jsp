<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Restaurant" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Food Delivery | Restaurants</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, Helvetica, sans-serif;
        }

        /* ===== PAGE BACKGROUND (UPDATED) ===== */
        body {
            background: linear-gradient(
                to bottom,
                #fff5f5,
                #fefefe,
                #f7f7f7
            );
            min-height: 100vh;
        }

        /* ===== NAVBAR ===== */
        .navbar {
            background-color: #e23744;
            padding: 15px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            color: white;
            box-shadow: 0 4px 10px rgba(0,0,0,0.15);
        }

        .navbar h1 {
            font-size: 24px;
            letter-spacing: 1px;
        }

        .nav-links {
            display: flex;
            align-items: center;
        }

        .nav-links a {
            color: white;
            text-decoration: none;
            margin-left: 25px;
            font-size: 16px;
            font-weight: bold;
        }

        .nav-links a:hover {
            text-decoration: underline;
        }

        /* ===== SEARCH ===== */
        .search-form {
            display: inline-flex;
            align-items: center;
            margin-right: 20px;
        }

        .search-form input {
            padding: 6px 10px;
            border-radius: 4px;
            border: none;
            outline: none;
        }

        .search-form button {
            margin-left: 5px;
            padding: 6px 12px;
            background: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
        }

        /* ===== CONTAINER ===== */
        .container {
            max-width: 1200px;
            margin: 35px auto;
            padding: 0 20px;
        }

        /* ===== GRID ===== */
        .restaurant-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(270px, 1fr));
            gap: 30px;
        }

        /* REMOVE BLUE UNDERLINE */
        .restaurant-grid a {
            text-decoration: none;
            color: inherit;
            display: block;
        }

        /* ===== CARD ===== */
        .card {
            background-color: #ffffff;
            border-radius: 14px;
            overflow: hidden;
            border: 2px solid transparent;
            box-shadow: 0 8px 20px rgba(0,0,0,0.12);
            transition: transform 0.3s ease,
                        box-shadow 0.3s ease,
                        border 0.3s ease;
        }

        .card:hover {
            transform: translateY(-6px) scale(1.02);
            border: 2px solid #e23744;
            box-shadow:
                0 0 18px rgba(226,55,68,0.6),
                0 18px 30px rgba(0,0,0,0.2);
        }

        .card img {
            width: 100%;
            height: 170px;
            object-fit: cover;
            transition: transform 0.4s ease;
        }

        .card:hover img {
            transform: scale(1.06);
        }

        .card-body {
            padding: 15px;
        }

        .card-title {
            font-size: 19px;
            font-weight: 700;
            margin-bottom: 6px;
            color: #222;
        }

        .rating-time {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin: 8px 0;
            font-size: 14px;
        }

        .rating {
            background-color: #24963f;
            color: white;
            padding: 4px 9px;
            border-radius: 6px;
            font-weight: bold;
            font-size: 13px;
            box-shadow: 0 0 6px rgba(36,150,63,0.6);
        }

        .desc {
            font-size: 14px;
            color: #666;
            margin: 6px 0;
        }

        .address {
            font-size: 13px;
            color: #888;
        }

        .location {
            margin-top: 6px;
            font-size: 13px;
            font-weight: 600;
            color: #444;
        }
    </style>
</head>

<body>

<!-- ===== NAVBAR ===== -->
<div class="navbar">
    <h1>FoodExpress</h1>

    <div class="nav-links">
        <form action="searchRestaurants" method="get" class="search-form">
            <input type="text" name="keyword" placeholder="Search restaurants..." required>
            <button type="submit">Search</button>
        </form>

        <a href="restaurantServlet">Home</a>
        <a href="login.html">Login</a>
        <a href="cart.jsp">Cart</a>
        <a href="signup.jsp">SignUp</a>
        <a href="profile.jsp">Profile</a>
    </div>
</div>

<!-- ===== RESTAURANT LIST ===== -->
<div class="container">
    <div class="restaurant-grid">

        <%
            List<Restaurant> allRestaurants =
                    (List<Restaurant>) request.getAttribute("allRestaurants");

            if (allRestaurants != null && !allRestaurants.isEmpty()) {
                for (Restaurant restaurant : allRestaurants) {
        %>

        <a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">
            <div class="card">
                <img src="<%= restaurant.getImagePath() %>" alt="<%= restaurant.getName() %>">

                <div class="card-body">
                    <div class="card-title"><%= restaurant.getName() %></div>

                    <div class="rating-time">
                        <span class="rating"><%= restaurant.getRating() %> ★</span>
                        <span><%= restaurant.getDeliveryTime() %> mins</span>
                    </div>

                    <div class="desc"><%= restaurant.getCuisineType() %></div>
                    <div class="address"><%= restaurant.getAddress() %></div>
                    <div class="location">Bangalore</div>
                </div>
            </div>
        </a>

        <%
                }
            } else {
        %>
            <h2 style="color:red; text-align:center;">
                No restaurants available
            </h2>
        <%
            }
        %>

    </div>
</div>

</body>
</html>
