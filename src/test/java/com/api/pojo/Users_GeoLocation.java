package com.api.pojo;

public class Users_GeoLocation {
	
	private String lat;
	private String lng;
	
	public Users_GeoLocation(String lat, String lng) {
		this.lat = lat;
		this.lng = lng;
	}
	
	public String getLat() {
		return lat;
	}
	
	public void setLat(String lat) {
		this.lat = lat;
	}
	
	public String getLng() {
		return lng;
	}
	
	public void setLng(String lng) {
		this.lng = lng;
	}
	

}
