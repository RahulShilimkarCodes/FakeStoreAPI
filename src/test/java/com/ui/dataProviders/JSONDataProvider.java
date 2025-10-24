package com.ui.dataProviders;

import java.util.List;

import org.testng.annotations.DataProvider;
import com.api.pojo.Products;
import com.api.utilities.JSONDataReader;
import com.fasterxml.jackson.core.type.TypeReference;

public class JSONDataProvider {
	
	@DataProvider(name = "JsonProductData")
	public static Object[][] jsonDataProvider()
	{
		return JSONDataReader.jsonDataProvider("productData", new TypeReference<List<Products>>() {});
	}

}
