<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List, com.tap.model.Menu" %>
    
    
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Restaurant Menu</title>

    <style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Segoe UI", Roboto, Arial, sans-serif;
    }

    body {
        background-color: #f6f6f6;
    }

    /* ===== HEADER ===== */
    .header {
        background-color: #e23744;
        color: white;
        padding: 18px;
        text-align: center;
        font-size: 26px;
        font-weight: bold;
        letter-spacing: 0.5px;
    }

    /* ===== MENU GRID (AUTO RESPONSIVE) ===== */
    .menu-container {
        max-width: 1200px;
        margin: 30px auto;
        padding: 0 20px;
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 25px;
    }

    /* ===== MENU CARD ===== */
    .menu-card {
        background-color: #fff;
        border-radius: 14px;
        overflow: hidden;
        box-shadow: 0 6px 16px rgba(0,0,0,0.12);
        transition: all 0.3s ease;
        border: 2px solid transparent;
    }

    .menu-card:hover {
        transform: translateY(-6px);
        border-color: #e23744;
        box-shadow: 0 0 18px rgba(226,55,68,0.6);
    }

    .menu-card img {
        width: 100%;
        height: 160px;
        object-fit: cover;
    }

    .menu-details {
        padding: 15px;
        text-align: center;
    }

    .menu-name {
        font-size: 18px;
        font-weight: 600;
        color: #333;
        margin-bottom: 6px;
    }

    .menu-desc {
        font-size: 13px;
        color: #666;
        height: 36px;
        overflow: hidden;
        margin-bottom: 8px;
    }

    .menu-price {
        font-size: 17px;
        font-weight: bold;
        color: #24963f;
        margin-bottom: 12px;
    }

    /* ===== ADD TO CART BUTTON ===== */
    .add-btn {
        background-color: #e23744;
        color: white;
        border: none;
        padding: 10px 18px;
        border-radius: 25px;
        font-size: 14px;
        font-weight: bold;
        cursor: pointer;
        transition: all 0.3s ease;
        width: 100%;
    }

    .add-btn:hover {
        background-color: #c91f2f;
        box-shadow: 0 4px 10px rgba(226,55,68,0.6);
    }
</style>

</head>

<body>

<div class="header">
    Restaurant Menu
</div>

<div class="menu-container">

<% 
 List<Menu> allmenusByRestaurant = (List<Menu>)request.getAttribute("allmenusByRestaurant");
for (Menu menu : allmenusByRestaurant) {
	
	%>
	
	 



    <!-- MENU ITEM -->
    <div class="menu-card">
        <img src="<%=menu.getImagePath() %>" alt="<%=menu.getName() %>">

        <div class="menu-details">
            
            <div class="menu-name"><%=menu.getName() %></div>
            <div class="menu-desc">
                <%=menu.getDescription() %>
            </div>
            <div class="menu-price">₹<%=menu.getPrice() %></div>
            
            
        
        
   <form action="cart" method="get">
      <!-- Match parameter names with CartServlet -->
      <input type="hidden" name="action" value="add">
      <input type="hidden" name="itemId" value="<%= menu.getMenuId() %>">
      <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">
      <input type="hidden" name="quantity" value="1">
      <button type="submit" class="add-btn">Add To Cart</button>
  </form>
     </div>
        
    </div>
    
    
    
    
    
    
   
    
    
    
    
    <% 

 }
%>   

</div>

</body>
</html>
