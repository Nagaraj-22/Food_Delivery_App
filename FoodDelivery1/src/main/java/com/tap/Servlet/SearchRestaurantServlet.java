package com.tap.Servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/searchRestaurants")
public class SearchRestaurantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        System.out.println("Search keyword = [" + keyword + "]");

        RestaurantDAO restaurantDAO = new RestaurantDAOImpl();
        List<Restaurant> restaurantList =
                restaurantDAO.searchRestaurants(keyword);

        System.out.println("Restaurants found = " + restaurantList.size());

        // ✅ IMPORTANT: attribute name must match JSP
        request.setAttribute("allRestaurants", restaurantList);

        RequestDispatcher rd =
                request.getRequestDispatcher("Restaurant.jsp");
        rd.forward(request, response);
    }
}

