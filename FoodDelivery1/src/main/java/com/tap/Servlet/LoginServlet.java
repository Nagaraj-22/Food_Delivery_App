package com.tap.Servlet;

import java.io.IOException;

import com.tap.DAOImpl.UserImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserImpl userDAO = new UserImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️⃣ Read form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 2️⃣ Fetch user by username
        User user = userDAO.getUserByUsername(username);

        // 3️⃣ Validate credentials
        if (user != null && user.getPassword().equals(password)) {
        	
        	
            // 4️⃣ Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // 5️⃣ Redirect to home page
            response.sendRedirect("restaurantServlet");

        } else {
            // ❌ Invalid credentials
            response.sendRedirect("login.html?error=invalid");
        }
    }
}
