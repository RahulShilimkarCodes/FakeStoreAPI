package com.api.pojo;

public class Products {
	
	private String title;
	private float price;
	private String description;
	private String image;
	private String category;
	
	public Products()
	{
	}
	
	public Products(String title, float price, String description, String image, String category)
	{
		this.title=title;
		this.price=price;
		this.description=description;
		this.image=image;
		this.category=category;
	}
	
	
	public void setTitle(String title)
	{
		this.title = title;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
	
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

}
