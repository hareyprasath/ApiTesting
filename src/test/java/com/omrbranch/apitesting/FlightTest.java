package com.omrbranch.apitesting;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omrbranch.pojo.AllFlight;
import com.omrbranch.pojo.Datum;
import com.omrbranch.pojo.Support;

public class FlightTest {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {

		File file = new File("C:\\Workspaces\\Automation Testing\\ApiTesting\\src\\test\\resources\\HariFlight.json");
		ObjectMapper mapper = new ObjectMapper();

		ArrayList<Datum> dt = new ArrayList<Datum>();
		Datum d1 = new Datum(548, "AirIndia", "India", "87", "https://en.wikipedia.org//wiki//Air_India");
		Datum d2 = new Datum(573, "AirIndia", "India", "54", "https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
		Datum d3 = new Datum(576, "AirIndia", "India", "87", "https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
		Datum d4 = new Datum(630, "AirIndia", "India", "67", "https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
		Datum d5 = new Datum(636, "AirIndia", "India", "97", "https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
		Datum d6 = new Datum(656, "AirIndia", "India", "87", "https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");

		dt.add(d1);
		dt.add(d2);
		dt.add(d3);
		dt.add(d4);
		dt.add(d5);
		dt.add(d6);

		Support support = new Support("https://www.omrbranch.com",
				"For Joining Automation Course, Please Contact-Velmurugan 9944152058");

		AllFlight allFlight = new AllFlight(1, 6, 17575, 2930, dt,support);

		mapper.writeValue(file, allFlight);

		System.out.println("done******************");

		// read value from json file

//		File file = new File("C:\\Workspaces\\Automation Testing\\ApiTesting\\src\\test\\resources\\Flights.json");
//		ObjectMapper mapper = new ObjectMapper();
//		AllFlight flightTest = mapper.readValue(file, AllFlight.class);
//
//		int page = flightTest.getPage();
//		System.out.println(page);
//
//		int per_page = flightTest.getPer_page();
//		System.out.println(per_page);
//
//		int total = flightTest.getTotal();
//		System.out.println(total);
//
//		int total_pages = flightTest.getTotal_pages();
//		System.out.println(total_pages);
//
//		ArrayList<Datum> data = flightTest.getData();
//
//		for (Datum datum : data) {
//			System.out.println(datum.getId());
//			System.out.println(datum.getFlightName());
//			System.out.println(datum.getCountry());
//			System.out.println(datum.getDestinations());
//			System.out.println(datum.getuRL());
//
//		}
//
//		Support support = flightTest.getSupport();
//		System.out.println(support.getUrl());
//		System.out.println(support.getText());

	}

}
