package com.api.testCases;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.apache.groovy.json.internal.Dates;
import org.testng.annotations.Test;

import com.api.payloads.CartPayload;
import com.api.pojo.Carts;
import com.api.routes.EndPoints;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class CartTests extends BaseClass{
	
	@Test
	public void testGetAllCarts()
	{
		given()
		.when()
			.get(EndPoints.GET_ALL_CARTS)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testGetCartById()
	{
		int cartId = configReader.getIntegerProperty("cartId");
		given()
			.pathParam("id", cartId)
		.when()
			.get(EndPoints.GET_CART_BY_ID)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.body("id", equalTo(cartId))
			.log().body();
	}
	
	@Test
	public void testGetCartByDateRange()
	{
		String startDate = configReader.getStringProperty("startDate");
		String endDate = configReader.getStringProperty("endDate");
		
		Response response =
		given()
			.pathParam("startdate", startDate)
			.pathParam("enddate", endDate)
		.when()
			.get(EndPoints.GET_CARTS_BY_DATE_RANGE)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<String> jsonDates = jsonResponse.getList("date",String.class);
		
		boolean correctDateRange = validateCartDatesWithInRange(jsonDates,startDate,endDate);
		
		assertThat(correctDateRange, is(true));
	}
	
	@Test
	public void testGetUserCart()
	{
		int userId = configReader.getIntegerProperty("userId");
		
		given()
			.pathParam("userId", userId)
		.when()
			.get(EndPoints.GET_USER_CART)
		.then()
			.statusCode(200)
			.body("userId", everyItem(equalTo(userId)))
			.log().body();		
	}
	
	@Test
	public void testGetCartsWithLimit()
	{
		
		int limit = configReader.getIntegerProperty("limit");
		
		given()
			.pathParam("limit", limit)
		.when()
			.get(EndPoints.GET_CARTS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", equalTo(limit))
			.body("size()", lessThanOrEqualTo(limit))
			.log().body();
	}
	
	@Test
	public void testGetCartsWithAscendingSortingOrder()
	{
		
		Response response =
		given()
			.pathParam("order", "asc")
		.when()
			.get(EndPoints.GET_CARTS_SORTED)
		.then()
			.statusCode(200)
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<Integer> cartId = jsonResponse.getList("id",Integer.class);
		
		boolean sortOrder = isSortedAscending(cartId);
		
		assertThat(sortOrder,is(true));
	}
	
	@Test
	public void testGetCartsWithDescendingSortingOrder()
	{
		
		Response response =
		given()
			.pathParam("order", "desc")
		.when()
			.get(EndPoints.GET_CARTS_SORTED)
		.then()
			.statusCode(200)
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<Integer> cartId = jsonResponse.getList("id",Integer.class);
		
		boolean sortOrder = isSortedDescending(cartId);
		
		assertThat(sortOrder,is(true));
	}
	
	@Test
	public void testCreateCart()
	{
		int userId = configReader.getIntegerProperty("userId");
		
		Carts newCart = CartPayload.cartsPayload(userId);
		
		given()
			.contentType(ContentType.JSON)
			.body(newCart)
		.when()
			.post(EndPoints.CREATE_CART)
		.then()
			.statusCode(201)
			.body("id",notNullValue())
			.body("size()",greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testUpdateCart()
	{
		int userId = configReader.getIntegerProperty("userId");
		int cartId = configReader.getIntegerProperty("cartId");
		
		Carts newCart = CartPayload.cartsPayload(userId);
		
		given()
			.contentType(ContentType.JSON)
			.body(newCart)
			.pathParam("cartId", cartId)
		.when()
			.put(EndPoints.UPDATE_CART)
		.then()
			.statusCode(200)
			.body("id",notNullValue())
			.body("size()",greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testDeleteCart()
	{
		int cartId = configReader.getIntegerProperty("cartId");
			
		given()
			.pathParam("cartId", cartId)
		.when()
			.put(EndPoints.DELETE_CART)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	

}
