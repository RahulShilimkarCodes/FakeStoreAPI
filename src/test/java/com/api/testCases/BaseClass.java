package com.api.testCases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.testng.annotations.BeforeClass;

import com.api.routes.EndPoints;
import com.api.utilities.ConfigPropertiesReader;

import io.restassured.RestAssured;

public class BaseClass {
	
	ConfigPropertiesReader configReader;
	String loginToken;
	
	
	@BeforeClass
	public void setUp()
	{
		RestAssured.baseURI = EndPoints.BASE_URL;
		configReader = new ConfigPropertiesReader();
		
	}
	
	public boolean isSortedDescending(List<Integer> productList)
	{
		
		for(int i = 0; i < productList.size()-1 ;  i++)
		{
			if(productList.get(i) < productList.get(i+1)) {
				return false;	
			}
		}
		
		return true;
	}
	
	
	public boolean isSortedAscending(List<Integer> productList)
	{
		for(int i = 0 ; i < productList.size() -1  ; i++)
		{
			if(productList.get(i) > productList.get(i+1))
			{
				return false;
			}
		}
		
		return true;
	}
	
	public boolean isSpecificCategory(List<String> category)
	{
		
		for(int i = 0 ; i < category.size() - 1 ; i++)
		{
			if(!(category.get(i).equals("electronics")))
			{
				return false;
			}
		}
		
		return true;
	}
	
	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	
	public boolean validateCartDatesWithInRange(List<String> cartDates, String startDate, String endDate)
	{

		LocalDate start = LocalDate.parse(startDate,FORMATTER);
		LocalDate end = LocalDate.parse(endDate,FORMATTER);
		
		for(String dateTime : cartDates)
		{
			LocalDate cartDate = LocalDate.parse(dateTime.substring(0,10), FORMATTER);
			if(cartDate.isBefore(start) || cartDate.isAfter(end))
			{
				return false;
			}
		}
		
		return true;
	}

}
