package com.api.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigPropertiesReader {
	
	FileInputStream fis;
	Properties prop;
	private static final String CONFIG_FILE_PATH = System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
	String propertyStringValue ;
	int propertyIntegerValue ;
	
	public ConfigPropertiesReader()
	{
		try {
			fis = new FileInputStream(CONFIG_FILE_PATH);
			prop=new Properties();
			prop.load(fis);
			
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
	}
	
	public String getStringProperty(String propertyKey)
	{
		propertyStringValue = prop.getProperty(propertyKey);
		return propertyStringValue;
	} 
	
	public int getIntegerProperty(String propertyKey)
	{
		propertyIntegerValue =  Integer.parseInt(prop.getProperty(propertyKey));
		return propertyIntegerValue;
	} 
	
	
}
	

