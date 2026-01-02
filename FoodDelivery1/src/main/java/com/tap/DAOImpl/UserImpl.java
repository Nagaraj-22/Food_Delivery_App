package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.utility.DbConnection;

public class UserImpl implements UserDAO{

	String ADD_USER = "INSERT INTO `user`(`username`,`password`, `email`, `address`, `role`, `createdDate`, `lastLoginDate`)"
			+ "values(?,?,?,?,?,?,?)";
	
	String GET_USER = "SELECT * FROM `user` WHERE `userId` = ?";
	
	
	@Override
	public void addUser(User u) {
		 Connection connection = DbConnection.getConnection();
		 
		 try {
		 PreparedStatement preparedStatement = connection.prepareStatement(ADD_USER);
		 
		 preparedStatement.setString(1, u.getUsername());
		 preparedStatement.setString(2, u.getPassword());
		 preparedStatement.setString(3, u.getEmail());
		 preparedStatement.setString(4, u.getAddress());	
		 preparedStatement.setString(5, u.getRole());
		 preparedStatement.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
		 preparedStatement.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
		 
		 preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public User getUser(int id) {
		
		
		Connection connection = DbConnection.getConnection();
		User u = null;
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(GET_USER);
			preparedStatement.setInt(1, id);
			
			ResultSet result = preparedStatement.executeQuery();
			
			while(result.next()) {
				int userId = result.getInt("userId");
				String username = result.getString("username");
				String password = result.getString("password");
				String email = result.getString("email");
				String address = result.getString("address");
				String role = result.getString("role");
				Timestamp createdDate = result.getTimestamp("createdDate");
				Timestamp lastLoginDate = result.getTimestamp("lastLoginDate");
				
				u = new User(userId, username, password, email, address, role, createdDate, lastLoginDate );
			}
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return u;
	}

	@Override
	public void updateUser(User u) {
		String UPDATE_USER = "UPDATE `user` SET `password` = ?, `email` = ?, `address` =?, `role`= ?"
				+ "WHERE `userId`=?";
		
		Connection connection = DbConnection.getConnection();
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USER);
			
			 preparedStatement.setString(1, u.getPassword());
			 preparedStatement.setString(2, u.getEmail());
			 preparedStatement.setString(3, u.getAddress());	
			 preparedStatement.setString(4, u.getRole());
			 preparedStatement.setInt(5, u.getUserId());
			 
			
			 preparedStatement.executeUpdate();			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	@Override
	public void deleteUser(int id) {
		String DELETE_USER = "DELETE FROM `user` WHERE `userId` = ?";
		
		Connection connection = DbConnection.getConnection();
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(DELETE_USER);
			preparedStatement.setInt(1, id);
			
			preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}
	
	public User getUserByUsername(String username) {

	    String QUERY = "SELECT * FROM `user` WHERE username = ?";
	    Connection connection = DbConnection.getConnection();
	    User user = null;

	    try {
	        PreparedStatement ps = connection.prepareStatement(QUERY);
	        ps.setString(1, username);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            user = new User(
	                rs.getInt("userId"),
	                rs.getString("username"),
	                rs.getString("password"),
	                rs.getString("email"),
	                rs.getString("address"),
	                rs.getString("role"),
	                rs.getTimestamp("createdDate"),
	                rs.getTimestamp("lastLoginDate")
	            );
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return user;
	}


	@Override
	public List<User> getAllUser() {
		
		
	  
		  String GET_ALL_USERS = "SELECT * FROM `user`";
		    Connection connection = DbConnection.getConnection();
		    List<User> users = new ArrayList<>();

		    try {
		        PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_USERS);
		        ResultSet result = preparedStatement.executeQuery();

		        while (result.next()) {
		            int userId = result.getInt("userId");
		            String username = result.getString("username");
		            String password = result.getString("password");
		            String email = result.getString("email");
		            String address = result.getString("address");
		            String role = result.getString("role");
		            Timestamp createdDate = result.getTimestamp("createdDate");
		            Timestamp lastLoginDate = result.getTimestamp("lastLoginDate");

		            User u = new User(userId, username, password, email, address, role, createdDate, lastLoginDate);
		            users.add(u);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return users;
	}
	
}
