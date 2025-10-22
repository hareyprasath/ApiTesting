package com.omrbranch.apitesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTest {

	public String createFlight() {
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

		String flightId = response.jsonPath().getString("data.id");

		return flightId;

	}

	public void getSingleFlight(String flightId) {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. Endpoint, req type
		Response response = reqSpec.get("https://www.omrbranch.com/api/flight/" + flightId);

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

	public void updateFlight(String flightId) {

		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. req body / payload

		reqSpec.body("{\r\n" + "    \"flightName\": \"Theni\",\r\n" + "    \"Country\": \"Tamil\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Endpoint, req type
		Response response = reqSpec.put("https://www.omrbranch.com/api/flight/" + flightId);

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

	public void updateFlightDes(String flightId) {

		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. req body / payload

		reqSpec.body("{\r\n" + "    \"flightName\": \"Harry\",\r\n" + "    \"Country\": \"Tamil\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Endpoint, req type
		Response response = reqSpec.patch("https://www.omrbranch.com/api/flight/" + flightId);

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

	public void deleteFlight(String flightId) {
		RequestSpecification reqSpec;

		// 1. Initialize the rest assured class

		reqSpec = RestAssured.given();

		// 2. Header(s), req body, auth
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 4. Endpoint, req type
		Response response = reqSpec.delete("https://www.omrbranch.com/api/flight/" + flightId);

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

	public void getListFlights() {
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
		SampleTest sample = new SampleTest();
		String flightId = sample.createFlight();

		sample.getSingleFlight(flightId);
		sample.updateFlight(flightId);
		sample.updateFlightDes(flightId);
		sample.deleteFlight(flightId);
		sample.getListFlights();

	}

}
