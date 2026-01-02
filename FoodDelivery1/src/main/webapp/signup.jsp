<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Sign Up</title>

<style>
body{
    margin:0;
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#ff416c,#ff4b2b);
    font-family:Arial, Helvetica, sans-serif;
}

.signup-card{
    background:#fff;
    padding:35px;
    width:380px;
    border-radius:15px;
    box-shadow:0 15px 30px rgba(0,0,0,0.2);
}

.signup-card h2{
    text-align:center;
    margin-bottom:20px;
    color:#333;
}

input, textarea{
    width:100%;
    padding:10px;
    margin:10px 0;
    border-radius:8px;
    border:1px solid #ccc;
}

textarea{
    resize:none;
}

button{
    width:100%;
    padding:12px;
    background:#ff4b2b;
    color:white;
    font-size:16px;
    border:none;
    border-radius:8px;
    cursor:pointer;
}

button:hover{
    background:#e63e22;
}

.login-link{
    text-align:center;
    margin-top:15px;
}

.login-link a{
    text-decoration:none;
    color:#ff4b2b;
    font-weight:bold;
}
</style>
</head>

<body>

<div class="signup-card">
    <h2>Create Account</h2>

    <form action="signup" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="email" name="email" placeholder="Email" required>
        <textarea name="address" placeholder="Delivery Address" rows="3" required></textarea>

        <button type="submit">Sign Up</button>
    </form>

    <div class="login-link">
        Already have an account?
        <a href="login.html">Login</a>
    </div>
</div>

</body>
</html>
