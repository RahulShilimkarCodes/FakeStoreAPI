package com.api.pojo;

/*
 * JSON Schema
 * 
 * fields:
{
    id:20,
    email:String,
    username:String,
    password:String,
    name:{
        firstname:String,
        lastname:String
        },
    address:{
    city:String,
    street:String,
    number:Number,
    zipcode:String,
    geolocation:{
        lat:String,
        long:String
        }
    },
    phone:String
}

we will create a POJO class per object  .. i.e Users,Name,Address,GeoLocation
 */

public class Users {
	
	private String email;
	private String userName;
	private String password;
	private Users_Name name;
	private Users_Address address;
	private String phone;
	
	public Users(String email, String userName, String password, Users_Name name, Users_Address address, String phone) {
		this.email = email;
		this.userName = userName;
		this.password = password;
		this.name = name;
		this.address = address;
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Users_Name getName() {
		return name;
	}

	public void setName(Users_Name name) {
		this.name = name;
	}

	public Users_Address getAddress() {
		return address;
	}

	public void setAddress(Users_Address address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
	
	
	

}
