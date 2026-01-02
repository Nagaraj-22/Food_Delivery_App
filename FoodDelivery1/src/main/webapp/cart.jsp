<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.Map" %>
<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>
    
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <style>
        body {
    background-color: #f4f5f7;
    display: flex;
    justify-content: center;
    padding: 40px 10px;
}

.cart-container {
    background: #ffffff;
    width: 420px;
    border-radius: 14px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
    padding: 25px;
}

.cart-title {
    font-size: 24px;
    font-weight: 700;
    margin-bottom: 20px;
    text-align: center;
}

.cart-item {
    padding: 15px 0;
    border-bottom: 1px solid #eee;
}

.item-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.item-name {
    font-size: 16px;
    font-weight: 600;
}

.item-price {
    font-size: 14px;
    color: #777;
}

.item-actions {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 10px;
}

.quantity-control {
    display: flex;
    align-items: center;
    gap: 10px;
}

.qty-btn {
    width: 28px;
    height: 28px;
    border-radius: 50%;
    border: none;
    background-color: #ff6f00;
    color: #fff;
    font-size: 16px;
    cursor: pointer;
}

.qty-btn:disabled {
    background-color: #ccc;
    cursor: not-allowed;
}

.remove-btn {
    background-color: #ffebee;
    border: none;
    color: #e53935;
    padding: 6px 12px;
    border-radius: 6px;
    font-size: 13px;
    cursor: pointer;
}

.total-section {
    margin-top: 20px;
    padding-top: 15px;
    border-top: 1px solid #eee;
    display: flex;
    justify-content: space-between;
    font-size: 18px;
    font-weight: 700;
}

.action-buttons {
    margin-top: 20px;
    display: flex;
    gap: 10px;
}

.add-more-btn {
    flex: 1;
    text-align: center;
    border: 2px solid #ff6f00;
    color: #ff6f00;
    padding: 12px;
    border-radius: 8px;
    font-weight: 600;
    text-decoration: none;
}

.checkout-btn {
    flex: 1;
    text-align: center;
    background-color: #ff6f00;
    color: white;
    padding: 12px;
    border-radius: 8px;
    font-weight: 700;
    text-decoration: none;
}

    </style>
</head>
<body>

    <div class="cart-container">
        <div class="cart-title">Your Cart</div>

<%
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
    %>
        <h3>Your cart is empty 🛒</h3>
      	<div class="action-buttons">
        	<a href="restaurantServlet" class="remove-btn"> Add Items</a>
		</div>
    <%  } else { 
            Map<Integer, CartItem> items = cart.getItems();
            Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");
        %>

        <% for (CartItem item : items.values()) { %>

<div class="cart-item">

    <div class="item-header">
        <div class="item-name"><%= item.getName() %></div>
        <div class="item-price">₹<%= item.getPrice() %></div>
    </div>

    <div class="item-actions">

        <div class="quantity-control">
            <form action="cart">
                <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                <input type="hidden" name="action" value="update">
                <button class="qty-btn" <% if(item.getQuantity()==1){ %>disabled<% } %>>−</button>
            </form>

            <strong><%= item.getQuantity() %></strong>

            <form action="cart">
                <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                <input type="hidden" name="action" value="update">
                <button class="qty-btn">+</button>
            </form>
        </div>

        <form action="cart">
            <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
            <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
            <input type="hidden" name="action" value="remove">
            <button class="remove-btn">Remove</button>
        </form>

    </div>
</div>

<% } %>


        <!-- Total Price -->
        <div class="total-section">
            <span>Total Price</span>
            <span>₹<%= cart.getTotalAmount() %></span>
        </div>

        <!-- Buttons -->
        <div class="action-buttons">
            <a href="menu?restaurantId=<%= session.getAttribute("oldRestaurantId") %>" class="add-more-btn">➕ Add More Items</a>
            <a href="checkout.jsp" class="checkout-btn">✔ Proceed to Checkout</a>
        </div>
    </div>
<% } %>
</body>
</html>
