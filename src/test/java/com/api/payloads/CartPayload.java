package com.api.payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.api.pojo.Cart_Products_Details;
import com.api.pojo.Carts;


public class CartPayload {
	
	private static final Random random = new Random();
	
	public static Carts cartsPayload(int userId)
	{
		List<Cart_Products_Details> productList = new ArrayList<>();
		
		int productId = random.nextInt(100);
		int quantity = random.nextInt(10)+1;			//+1 since it can give 0 as well
		
		Cart_Products_Details cartItems = new Cart_Products_Details(productId,quantity);
		productList.add(cartItems);
		
		SimpleDateFormat outputDate = new SimpleDateFormat("yyyy-mm-dd", Locale.ENGLISH);
		String date = outputDate.format(new Date());
		
		//since new Date() gives date in Web Feb 19 13:13:43 IST 2025 format, we use simpleDateFormat to format date as per YYYY-MM-DD
		
		Carts carts = new Carts(userId, date, productList);
		return carts;
	}
	
	

}
