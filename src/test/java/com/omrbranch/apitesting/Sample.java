package com.omrbranch.apitesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Sample {
	
	public static void main(String[] args) throws IOException, ParseException {
		//1. mention the path of JSON
		FileReader fileReader=new FileReader("C:\\Workspaces\\Automation Testing\\ApiTesting\\src\\test\\resources\\Employee.json");
		
		//2 create object for JSON parser class
		JSONParser jsonParser=new JSONParser();
		
		//3. pass the json file to fetch value
		Object object=jsonParser.parse(fileReader);
		
		// convert to JSON Object
		
		JSONObject jsonObject=(JSONObject) object;
		
		Object object2 = jsonObject.get("page");
	long page= (long) object2;
		System.out.println(page);
		
		
		Object object3 = jsonObject.get("per_page");
		long perPage=(long) object3;
		System.out.println(perPage);
		
		Object object4 = jsonObject.get("total");
		long total=(long) object4;
		System.out.println(total);
		
		Object object5 = jsonObject.get("total_pages");
		long totalPages=(long) object5;
		System.out.println(totalPages);
		
		Object object6 = jsonObject.get("data");
		JSONArray array=(JSONArray) object6;
		for (int i = 0; i < array.size(); i++) {
			Object object7 = array.get(i);
			JSONObject jsonObject2=(JSONObject) object7;
			Object id = jsonObject2.get("id");
			Object flightName = jsonObject2.get("flightName");
			Object country = jsonObject2.get("Country");
			Object destinations = jsonObject2.get("Destinations");
			Object url = jsonObject2.get("URL");
			System.out.println(id);
			System.out.println(flightName);
			System.out.println(country);
			System.out.println(destinations);
			System.out.println(url);		
			
		}
		
		Object object7 = jsonObject.get("support");
		JSONObject jsonObject2= (JSONObject) object7;
		Object object8 = jsonObject2.get("url");
		String objectUrl=(String) object8;
		System.out.println(objectUrl);
		
		
		
		Object object9 = jsonObject2.get("text");
		String objectText=(String) object9;
		System.out.println(objectText);
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	

}
