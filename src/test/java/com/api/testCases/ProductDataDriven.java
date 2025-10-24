package com.api.testCases;

import org.testng.annotations.Test;

import com.api.payloads.ProductPayload;
import com.api.pojo.Products;
import com.api.routes.EndPoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.restassured.path.json.JsonPath;
import static org.hamcrest.MatcherAssert.*;

public class ProductDataDriven  extends BaseClass{
	
	@Test(dataProvider="JsonProductData", dataProviderClass = com.ui.dataProviders.JSONDataProvider.class)
	public void testAddNewProduct(Products products)
	{
		Products productData = new Products(products.getTitle(),products.getPrice(),products.getDescription(),products.getImage(),products.getCategory());
		
		int productId =
				given()
					.contentType("application/json")
					.body(productData)
				.when()
					.post(EndPoints.CREATE_PRODUCT)
				.then()
					.statusCode(201)
					.body("id",notNullValue())
					.body("title", equalTo(productData.getTitle()))
					.log().body()
					.extract().response().jsonPath().getInt("id");
		
		System.out.println(productId);
		System.out.println("Created the Product =>>> "+productId);
		
		
			//Deleting the product
				given()
					.pathParam("id", productId)
				.when()
					.delete(EndPoints.DELETE_PRODUCT)
				.then()
					.statusCode(200);
				
				System.out.println("Deleted the Product =>>> "+productId);
	}

}
