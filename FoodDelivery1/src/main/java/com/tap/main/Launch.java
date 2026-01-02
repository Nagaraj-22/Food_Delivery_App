package com.tap.main;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOImpl.UserImpl;
import com.tap.model.User;

public class Launch {
	
	public static void main(String[] args) 
	{
		
		Scanner scan = new Scanner(System.in);
		
//		//insert user
//		System.out.println("Enter the username");
//		String username = scan.nextLine();
//		
//		System.out.println("Enter the password");
//		String password = scan.nextLine();
//		
//		System.out.println("Enter the email");
//		String email = scan.nextLine();
//		
//		System.out.println("Enter the address");
//		String address = scan.nextLine();
//		
//		System.out.println("Enter the role");
//		String role = scan.nextLine();
//		
//		User user = new User(username, password, email, address, role);
//		UserImpl ud = new UserImpl();
//		ud.addUser(user);
//		
//		System.out.println("Inserted");
//		
//		get user
		System.out.println("Enter the userId");
		int id = scan.nextInt();
		
		UserImpl ud = new UserImpl();
		User user = ud.getUser(id);
		System.out.println(user);
//		
		
//		System.out.println("Enter the userId");
//		int id = scan.nextInt();
//		
//		System.out.println("Enter the email");
//		String email = scan.next();
//		
//		UserImpl ud = new UserImpl();
//		User user = ud.getUser(id);
//		user.setEmail(email);
//		
//		ud.updateUser(user);
//		System.out.println(user);
//		
		
//		//delete user
//		System.out.println("Enter the userId");
//		int id = scan.nextInt();
//		UserImpl ud = new UserImpl();
//		ud.deleteUser(id);
//		System.out.println("Deleted");
//		
		 
		//getallusers
		
//		UserImpl ud = new UserImpl();
//
//	        System.out.println("------ All Users From Database ------");
//
//	        List<User> users = ud.getAllUser();
//
//	        for (User u : users) {
//	            System.out.println(
//	                    u.getUserId() + " | " +
//	                    u.getUsername() + " | " +
//	                    u.getPassword() + " | " +
//	                    u.getEmail() + " | " +
//	                    u.getAddress() + " | " +
//	                    u.getRole() + " | " +
//	                    u.getCreatedDate() + " | " +
//	                    u.getLastLoginDate()
//	            );
//	        }
//	
	        
	        
	        
	}
	

}
