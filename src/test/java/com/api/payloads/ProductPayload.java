package com.api.payloads;

import java.util.Random;

import com.api.pojo.Products;
import com.github.javafaker.*;

public class ProductPayload {
	
	private static final Faker faker = new Faker();
	private static final String[] categories = {"electronics", "books","sports","gifts","beauty"};
	private static final Random random = new Random();
	
	public static Products getProductPayload()
	{
		
		String productTitle = faker.commerce().productName();
		float productPrice = Float.parseFloat(faker.commerce().price());
		String productDescription = faker.lorem().sentence();
		String productImage = "https://static-assets-web.flixcart.com/batman-returns/batman-returns/p/images/fkheaderlogo_exploreplus-44005d.svg";
		String productCategory = categories[random.nextInt(categories.length)];
		
		Products product = new Products(productTitle,productPrice,productDescription,productImage,productCategory);
		return product;
	}
	
	
	
	
	
	

}
