package com.api.testCases;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.api.routes.EndPoints;

import io.restassured.module.jsv.JsonSchemaValidator;

public class SchemaTests extends BaseClass{
	
	@Test
	public void testProductSchema()
	{
		
		int productId = configReader.getIntegerProperty("productId");
		
		given()
			.pathParam("id",productId)
		.when()
			.get(EndPoints.GET_PRODUCT_BY_ID)
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json")); 		//we are using json-schema-validator dependency in pom.xml
	}
	
	@Test
	public void testCartSchema()
	{
		
		int cartId = configReader.getIntegerProperty("cartId");
		
		given()
			.pathParam("id",cartId)
		.when()
			.get(EndPoints.GET_CART_BY_ID)
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json")); 		//we are using json-schema-validator dependency in pom.xml
	}
	
	@Test
	public void testUserSchema()
	{
		
		int userId = configReader.getIntegerProperty("userId");
		
		given()
			.pathParam("id",userId)
		.when()
			.get(EndPoints.GET_USER_BY_ID)
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json")); 		//we are using json-schema-validator dependency in pom.xml
	}
	

}
