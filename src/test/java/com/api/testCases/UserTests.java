package com.api.testCases;

import org.testng.annotations.Test;

import com.api.payloads.UsersPayload;
import com.api.pojo.Users;
import com.api.routes.EndPoints;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.List;
public class UserTests extends BaseClass{
	
	@Test
	public void testGetAllUsers()
	{
		given()
		.when()
			.get(EndPoints.GET_ALL_USERS)
		.then()
			.statusCode(200)
			.contentType("application/json")
			.body("size()", greaterThan(0))
			.log().body();	
	}
	
	@Test
	public void testGetUserByID()
	{
		int userID = configReader.getIntegerProperty("userId");
		
		given()
			.pathParam("id", userID)
		.when()
			.get(EndPoints.GET_USER_BY_ID)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	@Test
	public void testGetUserWithLimit()
	{
		
		int responseLimit = configReader.getIntegerProperty("limit");
		
		given()
			.pathParam("limit", responseLimit)
		.when()
			.get(EndPoints.GET_USERS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", equalTo(responseLimit))
			.log().body();
	}
	
	@Test
	public void testAscendingSortingOrder()
	{
		Response response = 
		given()
			.pathParam("order","asc")
		.when()
			.get(EndPoints.GET_USERS_SORTED)
		.then()	
			.statusCode(200)
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<Integer> userList = jsonResponse.getList("id",Integer.class);
		
		isSortedAscending(userList);
		
		assertThat(isSortedAscending(userList) , is(true));
	}
	
	@Test
	public void testDescendingSortingOrder()
	{
		Response response = 
		given()
			.pathParam("order","desc")
		.when()
			.get(EndPoints.GET_USERS_SORTED)
		.then()	
			.statusCode(200)
			.log().body()
			.extract().response();
		
		JsonPath jsonResponse = new JsonPath(response.asString());
		
		List<Integer> userList = jsonResponse.getList("id",Integer.class);
		
		boolean descendingSorting = isSortedDescending(userList);
		
		assertThat(descendingSorting, is(true));

	}
	
	@Test
	public void testCreateUser()
	{
		Users userBody = UsersPayload.getUsersPayload();
		
		int userId = 
		given()
			.contentType(ContentType.JSON)
			.body(userBody)
		.when()
			.post(EndPoints.CREATE_USER)
		.then()
			.statusCode(201)
			.body("id", notNullValue())
			.log().body()
			.extract().response().jsonPath().getInt("id");
		
	}
	
	
	@Test
	public void testUpdateUser()
	{
		int userID = configReader.getIntegerProperty("userId");
		
		Users updatedUserBody = UsersPayload.getUsersPayload();
		
		given()
			.pathParam("id", userID)
			.contentType(ContentType.JSON)
			.body(updatedUserBody)
		.when()
			.put(EndPoints.UPDATE_USER)
		.then()
			.statusCode(200)
			.body("email", equalTo(updatedUserBody.getEmail()))
			.body("userName", equalTo(updatedUserBody.getUserName()))
			.body("password", equalTo(updatedUserBody.getPassword()))
			.log().body();
		
	}
	
	@Test
	public void testDeleteUser()
	{
		int userID = configReader.getIntegerProperty("userId");
		
		given()
			.pathParam("id", userID)
		.when()
			.delete(EndPoints.DELETE_USER)
		.then()
			.statusCode(200)
			.body("id", equalTo(userID))
			.log().body();
	}


}
