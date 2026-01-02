package com.tap.model;

import java.math.BigDecimal;

public class Restaurant {
	
	private int restaurantId;
	private String name;
	private String phone;
	private String address;
	private BigDecimal rating;
	private String cuisineType;
	private boolean isActive;
	private int deliveryTime;
	private int adminUserId;
	private String imagePath;
	
	
	public Restaurant() {
		super();
	}
	
	


	public Restaurant(String name, String phone, String address, BigDecimal rating, String cuisineType,
			boolean isActive, int deliveryTime, int adminUserId, String imagePath) {
		super();
		this.name = name;
		this.phone = phone;
		this.address = address;
		this.rating = rating;
		this.cuisineType = cuisineType;
		this.isActive = isActive;
		this.deliveryTime = deliveryTime;
		this.adminUserId = adminUserId;
		this.imagePath = imagePath;
	}




	public Restaurant(int restaurantId, String name, String phone, String address, BigDecimal rating,
			String cuisineType, boolean isActive, int deliveryTime, int adminUserId, String imagePath) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.phone = phone;
		this.address = address;
		this.rating = rating;
		this.cuisineType = cuisineType;
		this.isActive = isActive;
		this.deliveryTime = deliveryTime;
		this.adminUserId = adminUserId;
		this.imagePath = imagePath;
	}
	
	
	
	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public BigDecimal getRating() {
		return rating;
	}


	public void setRating(BigDecimal rating) {
		this.rating = rating;
	}


	public String getCuisineType() {
		return cuisineType;
	}


	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}


	public boolean isActive() {
		return isActive;
	}


	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}


	public int getDeliveryTime() {
		return deliveryTime;
	}


	public void setDeliveryTime(int deliveryTime) {
		this.deliveryTime = deliveryTime;
	}


	public int getAdminUserId() {
		return adminUserId;
	}


	public void setAdminUserId(int adminUserId) {
		this.adminUserId = adminUserId;
	}


	public String getImagePath() {
		return imagePath;
	}


	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}


	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", phone=" + phone + ", address="
				+ address + ", rating=" + rating + ", cuisineType=" + cuisineType + ", isActive=" + isActive
				+ ", deliveryTime=" + deliveryTime + ", adminUserId=" + adminUserId + ", imagePath=" + imagePath + "]";
	}





	


	
}
