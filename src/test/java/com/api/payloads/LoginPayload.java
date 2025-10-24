package com.api.payloads;

import com.api.pojo.Login;
import com.github.javafaker.Faker;

public class LoginPayload {
	
	private static final Faker faker = new Faker();
	
	public static Login loginPayload()
	{
		String username = faker.name().username();
		String password = faker.internet().password();
		
		Login login = new Login(username,password);
		return login;
	}

}
