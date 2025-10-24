package com.api.pojo;

import java.util.List;

public class Carts {
	
	private int userId;
	private String date;
	private List<Cart_Products_Details> products;
	
	public Carts(int userId, String date, List<Cart_Products_Details> products)
	{
		this.userId = userId ;
		this.date = date;
		this.products = products;
	}
	
	
	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public List<Cart_Products_Details> getCartProducts()
	{
		return products;
	}
	
	public void setCartProducts(List<Cart_Products_Details> products)
	{
		this.products = products;
	}
	

}
