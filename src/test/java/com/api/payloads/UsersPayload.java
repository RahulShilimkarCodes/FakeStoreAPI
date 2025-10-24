package com.api.payloads;

import java.util.Random;

import com.api.pojo.Users;
import com.api.pojo.Users_Address;
import com.api.pojo.Users_GeoLocation;
import com.api.pojo.Users_Name;
import com.github.javafaker.Faker;

public class UsersPayload {
	
	private static final Faker faker = new Faker();
	private static final Random random = new Random();
	
	public static Users getUsersPayload()
	{
	
	String email = faker.internet().emailAddress();
	
	String userName = faker.name().username();
	String password = faker.internet().password();
	
	//Name Object
	String firstName = faker.name().firstName();
	String lastName = faker.name().lastName();
	
	Users_Name name = new Users_Name(firstName,lastName);
	
	//Address Object
	String city = faker.address().city();
	String street = faker.address().streetName();
	int number = random.nextInt(100);
	String zipcode = faker.address().zipCode();
	
	//GeoLocation Object
	String latitude = faker.address().latitude();
	String longitude = faker.address().longitude();
	
	Users_GeoLocation geoLocation = new Users_GeoLocation(latitude,longitude);
	
	Users_Address address = new Users_Address(city,street,number,zipcode,geoLocation);
	
	String phone = faker.phoneNumber().cellPhone();
	
	//Complete Payload
	
	Users users = new Users(email,userName,password,name,address,phone);
	
	return users;
	
	}

}
