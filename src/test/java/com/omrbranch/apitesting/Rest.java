package com.omrbranch.apitesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Rest {

	public void getSingleFlight() {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. Endpoint, req type
		Response response = reqSpec.get("https://www.omrbranch.com/api/flight/52591");

		// 4. Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
	}

	public void createFlight() {

		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. req body / payload

		reqSpec.body("{\r\n" + "    \"flightName\": \"AirIndia\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Endpoint, req type
		Response response = reqSpec.post("https://www.omrbranch.com/api/flights");

		// Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}
	
	public void updateFlight() {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. req body / payload

		reqSpec.body("{\r\n" + "    \"flightName\": \"Hari\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Endpoint, req type
		Response response = reqSpec.put("https://www.omrbranch.com/api/flight/52882");

		// Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
		

	}
	
	private void updateFlightDest() {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. req body / payload

		reqSpec.body("{\r\n" + "    \"flightName\": \"Hari\",\r\n" + "    \"Country\": \"England\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Endpoint, req type
		Response response = reqSpec.patch("https://www.omrbranch.com/api/flight/52882");

		// Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}
	
	private void deleteFlight() {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		
		// 4. Endpoint, req type
		Response response = reqSpec.delete("https://www.omrbranch.com/api/flight/52882");

		// Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);


	}
	
	private void listFlight() {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. Endpoint, req type
		Response response = reqSpec.get("https://www.omrbranch.com/api/flights?page=1");

		// 4. Get the status code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Res Body--asString
		String asString = response.asString();
		System.out.println(asString);

		// Res Body---- asPrettyString
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		
		

	}
	
	
	
	
	
	

	public static void main(String[] args) {
		Rest rest = new Rest();
//		System.out.println("*************Single flight***********");
//		rest.getSingleFlight();
//		System.out.println("###############Create flight#####################");
//		rest.createFlight();
//		System.out.println("###############update flight#####################");
//		rest.updateFlight();
//		System.out.println("*******update flight destination*********");
//		rest.updateFlightDest();
//		System.out.println("********delete flight************");
//		rest.deleteFlight();
rest.listFlight();
	}

}
