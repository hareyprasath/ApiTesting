package com.omrbranch.apitesting;

import com.omrbranch.baseclass.BaseClass;

import io.restassured.response.Response;

public class Test extends BaseClass {

	public String createFlight() {

		// 1. init RestAssured
		initRestAssured();
		// 2. Header
		addHeader("Content-Type", "application/json");
		// 3. Req Body
		addPayload("{\r\n" + "    \"flightName\": \"AirIndia\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");
		// 4. req type, Endpoint
		Response response = getRequest("POST", "/flights");
		printResponse(response);

		String flightId = getJsonPathString(response, "data.id");
		System.out.println(flightId);
		return flightId;
	}

	public void getSingleFlight(String flightId) {
		initRestAssured();
		addHeader("Content-Type", "application/json");
		Response response = getRequest("GET", "/flight/" + flightId);
		printResponse(response);

	}

	public void updateFlight(String flightId) {
		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n" + "    \"flightName\": \"Emirates\",\r\n" + "    \"Country\": \"Dubai\",\r\n"
				+ "    \"Destinations\": \"100\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}"
				);
		Response response = getRequest("PUT", "/flight/" + flightId);
		printResponse(response);

	}

	public void updateFlightDesc(String flightId) {
		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n" + "    \"flightName\": \"Emirates\",\r\n" + "    \"Country\": \"Dubai\",\r\n"
				+ "    \"Destinations\": \"500\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		Response response = getRequest("PATCH", "/flight/"+flightId);
		printResponse(response);
		
		
	}
	

	public void deleteFlight(String flightid) {
		initRestAssured();
		addHeader("Content-Type", "application/json");
		Response response = getRequest("DELETE", "/flight/"+flightid);
		printResponse(response);
		

	}

	public void getListFlight() {
		initRestAssured();
		addHeader("Cntent-Type", "application/json");
		Response response = getRequest("GET", "/flights?page=1");
		printResponse(response);

	}

	public static void main(String[] args) {
		Test test = new Test();
		String flightId = test.createFlight();
		test.getSingleFlight(flightId);
		test.updateFlight(flightId);
		test.updateFlightDesc(flightId);
		test.deleteFlight(flightId);
		test.getListFlight();

	}

}
