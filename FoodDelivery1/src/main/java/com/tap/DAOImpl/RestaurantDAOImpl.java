package com.tap.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.model.User;
import com.tap.utility.DbConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

	private static final String ADD_RESTAURANT = "INSERT INTO `restaurant`(`name`, `phone`, `address`, "
			+ "`rating`, `cuisineType`, `isActive`, `deliveryTime`, `adminUserId`, `imagepath`)"
			+"values(?,?,?,?,?,?,?,?,?)";
	private static final String GET_RESTAURANT = "SELECT * FROM `restaurant` WHERE `restaurantId` = ?" ;
	private static final String UPDATE_RESTAURANT = "UPDATE `restaurant` SET `address`=?, `cuisineType` = ?, `deliveryTime`= ?, `imagePath`= ? "
			+ "WHERE `restaurantId` = ?";

	@Override
	public void addRestaurant(Restaurant restaurant) {
		Connection connection = DbConnection.getConnection();
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(ADD_RESTAURANT);
			
			
			
			preparedStatement.setString(1, restaurant.getName());
			preparedStatement.setString(2, restaurant.getPhone());
			preparedStatement.setString(3, restaurant.getAddress());
			preparedStatement.setBigDecimal(4, restaurant.getRating());
			preparedStatement.setString(5, restaurant.getCuisineType());
			preparedStatement.setBoolean(6, restaurant.isActive());
			preparedStatement.setInt(7, restaurant.getDeliveryTime());
			preparedStatement.setInt(8, restaurant.getAdminUserId());
			preparedStatement.setString(9, restaurant.getImagePath());
			
			preparedStatement.executeUpdate();
			
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		Connection connection = DbConnection.getConnection();
		Restaurant restaurant = null;
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(GET_RESTAURANT);
			
			preparedStatement.setInt(1, restaurantId);
			
			ResultSet result = preparedStatement.executeQuery();
			
			while(result.next()) {
				
				 restaurantId = result.getInt("restaurantId");
				 String name = result.getString("name");
				 String phone = result.getString("phone");
				 String address = result.getString("address");
				 BigDecimal rating = result.getBigDecimal("rating");
				 String cuisineType = result.getString("cuisineType");
				 boolean isActive = result.getBoolean("isActive");
				 int deliveryTime = result.getInt("deliveryTime");
				 int adminUserId = result.getInt("adminUserId");
				 String imagepath = result.getString("imagepath");
				 
				 restaurant = new Restaurant(restaurantId, name, phone, address, rating, cuisineType, isActive, deliveryTime, adminUserId, imagepath);
			
			}	
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return restaurant ;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		Connection connection = DbConnection.getConnection();
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_RESTAURANT);
			
			preparedStatement.setString(1, restaurant.getAddress());
			preparedStatement.setString(2, restaurant.getCuisineType());
			preparedStatement.setInt(3, restaurant.getDeliveryTime());
			preparedStatement.setString(4, restaurant.getImagePath());
			preparedStatement.setInt(5, restaurant.getRestaurantId()); 
			
			preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		
String DELETE_RESTAURANT = "DELETE FROM `Restaurant` WHERE `restaurantId` = ?";
		
		Connection connection = DbConnection.getConnection();
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(DELETE_RESTAURANT);
			preparedStatement.setInt(1, restaurantId);
			
			preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		
		  String GET_ALL_RESTAURANTS = "SELECT * FROM `restaurant`";
		    Connection connection = DbConnection.getConnection();
		    List<Restaurant> restaurant = new ArrayList<>();
		    
		    try {
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_RESTAURANTS);
				ResultSet result = preparedStatement.executeQuery();
				
				while(result.next()) {
					
					 int restaurantId = result.getInt("restaurantId");
					 String name = result.getString("name");
					 String phone = result.getString("phone");
					 String address = result.getString("address");
					 BigDecimal rating = result.getBigDecimal("rating");
					 String cuisineType = result.getString("cuisineType");
					 boolean isActive = result.getBoolean("isActive");
					 int deliveryTime = result.getInt("deliveryTime");
					 int adminUserId = result.getInt("adminUserId");
					 String imagepath = result.getString("imagepath");
					 
					 Restaurant r = new Restaurant(restaurantId, name, phone, address, rating, cuisineType, isActive, deliveryTime, adminUserId, imagepath);
					 restaurant.add(r);
				}
				
		
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		    
		    
			return restaurant;

		    

		        
	
	}
	@Override
	public List<Restaurant> searchRestaurants(String keyword) {

	    List<Restaurant> list = new ArrayList<>();

	    String query = """
	        SELECT * FROM restaurant
	        WHERE name LIKE ?
	           OR cuisine LIKE ?
	           OR address LIKE ?
	    """;

	    try (Connection con = DbConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        String search = "%" + keyword + "%";

	        ps.setString(1, search);
	        ps.setString(2, search);
	        ps.setString(3, search);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Restaurant r = new Restaurant();

	            r.setRestaurantId(rs.getInt("restaurant_id"));
	            r.setName(rs.getString("name"));
	            r.setCuisineType(rs.getString("cuisine"));
	            r.setAddress(rs.getString("address"));
	            r.setRating(rs.getBigDecimal("rating"));
	            r.setDeliveryTime(rs.getInt("delivery_time"));
	            r.setImagePath(rs.getString("image_url"));

	            list.add(r);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	
	
}
