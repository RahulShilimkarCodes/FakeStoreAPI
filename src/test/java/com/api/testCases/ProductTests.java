package com.api.testCases;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Collections;
import java.util.List;

import com.api.payloads.ProductPayload;
import com.api.pojo.Products;
import com.api.routes.EndPoints;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

import static org.hamcrest.MatcherAssert.*;

public class ProductTests extends BaseClass{
	
	int productID;
	
	@Test
	public void testGetAllProducts()
	{
		given()
		.when()
			.get(EndPoints.GET_ALL_PRODUCTS)		//baseURI is already setup in BaseClass
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testGetSingleProductByID()
	{
		int productID = configReader.getIntegerProperty("productId");
		
		given()
			.pathParam("id",productID)
		.when()
			.get(EndPoints.GET_PRODUCT_BY_ID)
		.then()
			.statusCode(200)
			.body("size()",greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testGetLimitedProducts()
	{
		
		given()
			.pathParam("limit",5)				//since URL has ?limit={limit} in it, else queryParam would have worked without ? in URL
		.when()
			.get(EndPoints.GET_PRODUCTS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", lessThan(6))
			.body("size()", equalTo(5))
			.log().body();
		
	}
	
	@Test
	public void testGetProductSortedDescendingOrder()
	{
		Response response = 
		given()
			.pathParam("order", "desc")
		.when()
			.get(EndPoints.GET_PRODUCTS_SORTED)
		.then()
			.statusCode(200)
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<Integer> productIDs = jsonResponse.getList("id",Integer.class);
		
		boolean descendingSorting = isSortedDescending(productIDs);
		
		assertThat(descendingSorting, is(true));
		
	}
	
	
	@Test
	public void testGetProductSortedAscendingOrder()
	{
		ResponseBody responseBody =
				given()
					.pathParam("order", "asc")
				.when()
					.get(EndPoints.GET_PRODUCTS_SORTED)
				.then()
					.statusCode(200)
					.log().body()
					.extract().response().body();
		
		JsonPath jsonResponse = new JsonPath(responseBody.asString());
		
		List<Integer> productList = jsonResponse.getList("id",Integer.class);
		
		boolean ascendingSorting = isSortedAscending(productList);
		
		assertThat(ascendingSorting, is(true));
				
	}
	
	
	@Test
	public void testGetAllProductCategories()
	{
		given()
		.when()
			.get(EndPoints.GET_ALL_CATEGORIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	@Test
	public void testGetSpecificProductCategories()
	{
		Response response = 
		given()
			.pathParam("category", "electronics")
		.when()
			.get(EndPoints.GET_PRODUCTS_BY_CATEGORIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.body("category", everyItem(notNullValue()))
			.body("category", everyItem(equalTo("electronics")))
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<String> categoryList = jsonResponse.getList("category", String.class);
		
		boolean categoryValidation = isSpecificCategory(categoryList);
		
		assertThat(categoryValidation,is(true));
	}
	
	
	@Test
	public void testCreateOrder()
	{
		
		Products productBody = ProductPayload.getProductPayload();
		
		productID = 
		given()
			.contentType("application/json")
			.body(productBody)
		.when()
			.post(EndPoints.CREATE_PRODUCT)
		.then()
			.statusCode(201)
			.body("id",notNullValue())
			.body("title", equalTo(productBody.getTitle()))
			.log().body()
			.extract().response().jsonPath().getInt("id");
		
	}
	
	@Test
	public void testUpdateProduct()
	{
		
		int getProductID = configReader.getIntegerProperty("productId");
		
		Products updatedPayload = ProductPayload.getProductPayload();
		
		given()
			.pathParam("id", getProductID)
			.contentType("application/json")
			.body(updatedPayload)
		.when()
			.put(EndPoints.UPDATE_PRODUCT)
		.then()
			.statusCode(200)
			.body("title",equalTo(updatedPayload.getTitle()))
			.body("price",equalTo(updatedPayload.getPrice()))
			.body("description",equalTo(updatedPayload.getDescription()))
			.log().body();
	}
	
	
	@Test
	public void testDeleteProduct()
	{
		int getProductID = configReader.getIntegerProperty("productId");
		given()
			.pathParam("id", getProductID)
		.when()
			.delete(EndPoints.DELETE_PRODUCT)
		.then()
			.statusCode(200)
			.log().body();
	}


}
