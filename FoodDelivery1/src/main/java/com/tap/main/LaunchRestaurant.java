package com.tap.main;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

public class LaunchRestaurant {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
//		System.out.println("Enter the Restaurant name");
//		String name = scan.nextLine();
//
//		System.out.println("Enter the Phone number");
//		String phone = scan.nextLine();
//
//		System.out.println("Enter the address");
//		String address = scan.nextLine();
//
//		System.out.println("Enter the rating");
//		BigDecimal rating = scan.nextBigDecimal();
//		scan.nextLine(); // consume newline
//
//		System.out.println("Enter the cuisineType");
//		String cuisineType = scan.nextLine();
//
//		System.out.println("isActive");
//		boolean isActive = scan.nextBoolean();
//		scan.nextLine(); // consume newline
//
//		System.out.println("Enter the deliveryTime");
//		int deliveryTime = scan.nextInt();
//		scan.nextLine(); // consume newline
//		
//		System.out.println("Enter the adminUserId");
//		int adminUserId = scan.nextInt();
//		scan.nextLine(); // consume newline
//
//
//		System.out.println("Enter the imagePath");
//		String imagePath = scan.nextLine();
//		
//		Restaurant restaurant = new Restaurant(name, phone, address, rating, cuisineType, isActive, deliveryTime, adminUserId, imagePath);
//		RestaurantDAOImpl rd = new RestaurantDAOImpl();
//		rd.addRestaurant(restaurant);
//		
//		System.out.println("INSERTED");
		
		
//		System.out.println("Enter the restaurantId");
//		int restaurantId = scan.nextInt();
//		
//		RestaurantDAOImpl rd = new RestaurantDAOImpl();
//		Restaurant restaurant = rd.getRestaurant(restaurantId);
//		System.out.println(restaurant);
//		
		
//		System.out.println("Enter the restaurantId");
//		int restaurantId = scan.nextInt();
//		scan.nextLine();
//		
//		System.out.println("Enter the cuisineType");
//		String cuisineType = scan.nextLine();
//		
//		RestaurantDAOImpl rd = new RestaurantDAOImpl();
//		Restaurant restaurant = rd.getRestaurant(restaurantId);
//		restaurant.setCuisineType(cuisineType);
//		
//		rd.updateRestaurant(restaurant);
//		System.out.println(restaurant);
//		System.out.println("UPDATED");
//		
		
//		System.out.println("Enter the restaurantId");
//		int restaurantId = scan.nextInt();
//		RestaurantDAOImpl rd = new RestaurantDAOImpl();
//		rd.deleteRestaurant(restaurantId);
//		System.out.println("Deleted");
		
		//getallrestaurants
		
			RestaurantDAOImpl rd = new RestaurantDAOImpl();
	        System.out.println("------ All Users From Database ------");

	        
	        List<Restaurant> allRestaurants = rd.getAllRestaurants();


            for (Restaurant r : allRestaurants) {
                System.out.println("---------------");
                System.out.println("ID: " + r.getRestaurantId());
                System.out.println("Name: " + r.getName());
                System.out.println("Phone: " + r.getPhone());
                System.out.println("Address: " + r.getAddress());
                System.out.println("Rating: " + r.getRating());
                System.out.println("Cuisine: " + r.getCuisineType());
                System.out.println("Active: " + r.isActive());
                System.out.println("Delivery Time: " + r.getDeliveryTime() + " mins");
                System.out.println("Admin User ID: " + r.getAdminUserId());
                System.out.println("Image Path: " + r.getImagePath());
            }
		
		
		
		
	}
	
	
}
