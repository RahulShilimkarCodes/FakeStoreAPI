package com.api.testCases;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.api.payloads.LoginPayload;
import com.api.pojo.Login;
import com.api.routes.EndPoints;

import io.restassured.http.ContentType;

public class LoginTests extends BaseClass{
	
	@Test
	public void testInvalidLogin()
	{
		
		Login loginPayload = LoginPayload.loginPayload();
		
		given()
			.contentType(ContentType.JSON)
			.body(loginPayload)
		.when()
			.post(EndPoints.AUTH_LOGIN)
		.then()
			.statusCode(401)
			.log().body();
	}
	
	@Test
	public void testValidLogin()
	{
		String userName = configReader.getStringProperty("userName");
		String password = configReader.getStringProperty("password");
		
		Login login = new Login(userName,password);
		
		loginToken = given()
			.contentType(ContentType.JSON)
			.body(login)
		.when()
			.post(EndPoints.AUTH_LOGIN)
		.then()
			.statusCode(201)
			.body("token",notNullValue())
			.log().body()
			.extract().response().jsonPath().getString("token");
	}

}
