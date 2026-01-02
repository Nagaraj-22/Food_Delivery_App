<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.User" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>
body{
    margin:0;
    background:#f4f4f4;
    font-family:Arial, Helvetica, sans-serif;
}

.profile-container{
    max-width:500px;
    margin:80px auto;
    background:white;
    padding:30px;
    border-radius:15px;
    box-shadow:0 10px 25px rgba(0,0,0,0.15);
}

.profile-container h2{
    text-align:center;
    margin-bottom:25px;
}

.profile-item{
    margin:12px 0;
    font-size:16px;
}

.profile-item span{
    font-weight:bold;
}

.btn{
    display:block;
    margin-top:25px;
    padding:12px;
    text-align:center;
    background:#ff4b2b;
    color:white;
    text-decoration:none;
    border-radius:8px;
}

.btn:hover{
    background:#e63e22;
}
</style>
</head>

<body>

<%
    User user = (User) session.getAttribute("user");

    if(user == null){
        response.sendRedirect("login.html");
        return;
    }
%>

<div class="profile-container">
    <h2>My Profile</h2>

    <div class="profile-item"><span>Username:</span> <%= user.getUsername() %></div>
    <div class="profile-item"><span>Email:</span> <%= user.getEmail() %></div>
    <div class="profile-item"><span>Address:</span> <%= user.getAddress() %></div>
    <div class="profile-item"><span>Role:</span> <%= user.getRole() %></div>

    <a href="restaurantServlet" class="btn">Go to Home</a>
</div>

</body>
</html>
