package com.tap.Servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOImpl.UserImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String address = req.getParameter("address");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // (later you can hash)
        user.setEmail(email);
        user.setAddress(address);
        user.setRole("customer");
        user.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        user.setLastLoginDate(new Timestamp(System.currentTimeMillis()));

        UserImpl userImpl = new UserImpl();
        userImpl.addUser(user);
        
        req.getSession().setAttribute("user", user);

        // After successful signup → Login page
        resp.sendRedirect("profile.jsp");
    }
}
