package com.tap.Servlet;

import java.io.IOException;

import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.DAOImpl.OrdersDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.OrderItem;
import com.tap.model.Orders;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		User user = (User)session.getAttribute("user");
		int restaurantId = (Integer)session.getAttribute("oldRestaurantId");
		String address = req.getParameter("address");
		String paymentMethod = req.getParameter("paymentMethod");
		
		
		
		if(user == null) {
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			
			rd.forward(req, resp);
		}
		
		
		if(cart != null && user != null && !cart.getItems().isEmpty()) {
			
			Orders order = new Orders();
			
			order.setUserId(user.getUserId());
			order.setRestaurantId(restaurantId);
			order.setOrderDate(new java.sql.Timestamp(System.currentTimeMillis()).toString());
			order.setAddress(address);
			order.setStatus("pending");
			order.setPaymentMode(paymentMethod);
			
			
			
			double totalAmount = 0.0;
			
			for(CartItem item : cart.getItems().values()) {
				
				totalAmount = 	totalAmount + item.getQuantity()*item.getPrice();
				
				
			}
			
			order.setTotalAmount(totalAmount);
			
			 OrdersDAOImpl ordersDAOImpl = new OrdersDAOImpl();
			 
			 int orderId = ordersDAOImpl.addOrder(order);
			 System.out.println("Generated Order ID = " + orderId);
			 order.setOrderId(orderId);
			 session.setAttribute("order", order);
			 
			 for(CartItem item : cart.getItems().values()) {
					
					  int itemId = item.getMenuId();
					  int quantity = item.getQuantity();
					  double totalPrice = item.getPrice();
					  
					  OrderItem orderItem = new OrderItem();
					  
					  orderItem.setOrderId(orderId);
					  orderItem.setMenuId(itemId);
					  orderItem.setQuantity(quantity);
					  orderItem.setSubtotal(totalAmount);
					  
					  
					  OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();
					
					  orderItemDAOImpl.addOrderItem(orderItem);
					  
				}
			 
			 session.setAttribute("order", order);
			 session.setAttribute("orderItems", cart.getItems());

			 
			 
			 session.removeAttribute("cart");
			 
			 session.removeAttribute("oldRestaurantId");
			 
			 //resp.sendRedirect("order_confirmation.jsp");
			 
			 resp.sendRedirect("thankyou.jsp");
			 return;
			
		
		}else {
			resp.sendRedirect("cart.jsp");
		}
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
