package com.api.utilities;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.api.pojo.Products;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONDataReader {

	public static <T> Object[][] jsonDataProvider(String jsonDataFile, TypeReference<List<T>> typeRef)
	{
		
		//TypeReference - POJO file Name in T
		
		// Path to your JSON file
		String filePath = System.getProperty("user.dir")+"\\testData\\"+jsonDataFile+".json";
		File jsonFile = new File(filePath);
		
		 // Convert JSON array into List<Product>/POJO  -- de-serialization
		ObjectMapper mapper = new ObjectMapper();
		try {
			List<T> jsonDataList = mapper.readValue(jsonFile, typeRef);
			
			Object[][] testDataArray = new Object[jsonDataList.size()][1];		//1 since using class, if usine String name,String category,etc..use 2 or 3
			
			for(int i = 0 ; i < jsonDataList.size(); i++)
			{
				testDataArray[i][0] = jsonDataList.get(i);
			}
			
			return testDataArray;
			
			
		} catch (IOException e) {
			e.printStackTrace();
			return new Object[0][0];
		} 	
	}

}
