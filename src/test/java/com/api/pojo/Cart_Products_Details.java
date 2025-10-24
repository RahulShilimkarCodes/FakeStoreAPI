package com.api.pojo;

public class Cart_Products_Details {
	
	private int productId;
	private int quantity;
	
	public Cart_Products_Details(int productId, int quantity)
	{
		this.productId = productId;
		this.quantity = quantity;
	}
	
	public int getProductId()
	{
		return productId;
	}
	
	public void setProductId(int productId)
	{
		this.productId = productId;
	}
	
	public int getQuantity()
	{
		return quantity;
	}
	
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}

}
