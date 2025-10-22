package com.omrbranch.apitesting;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.addaddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addaddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Input_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Output_Pojo;
import com.omrbranch.pojo.getcitylist.CityList_Input_Pojo;
import com.omrbranch.pojo.getcitylist.CityList_Output_Pojo;
import com.omrbranch.pojo.getstatelist.DatumState;
import com.omrbranch.pojo.getstatelist.StateList_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class ApiLogin extends BaseClass {
	String stateIdText;
	String logtoken;
	int stateIdNum;
	int cityIdNum;
	String address_Id;

	public void login() {

		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("hariprasathk38@gmail.com", "Hari@123");

		Response response = getRequest("POST", "/postmanBasicAuthLogin");
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class); // upto this serialization

		// after this deserialization
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);

		logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		System.out.println(logtoken);
	}

	public void getStateList() {

		initRestAssured();
		addHeader("accept", "application/json");
		Response response = getRequest("GET", "/stateList");
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		// fing the state id of tamilnadu

		ArrayList<DatumState> stateList = stateList_Output_Pojo.getData();
		for (DatumState eachStateList : stateList) {
			String StateName = eachStateList.getName();
			if (StateName.equals("Tamil Nadu")) {
				stateIdNum = eachStateList.getId();
				stateIdText = String.valueOf(stateIdNum);
				System.out.println(stateIdNum);
				break;

			}

		}
	}

	public void getCityList() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateIdText);
		addPayload(cityList_Input_Pojo);

		Response response = getRequest("POST", "/cityList");
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.getcitylist.Datum> cityList = cityList_Output_Pojo.getData();
		for (com.omrbranch.pojo.getcitylist.Datum eachCityList : cityList) {

			String cityName = eachCityList.getName();

			if (cityName.equals("Yercaud")) {
				cityIdNum = eachCityList.getId();
				System.out.println(cityIdNum);
				break;
			}

		}

	}

	public void addUserAddress() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo("Mani", "V", "9944152058",
				"AK", stateIdNum, cityIdNum, 101, "600095", "CHennai", "Home");
		addPayload(addUserAddress_Input_Pojo);

		Response response = getRequest("POST", "/addUserAddress");
		printResponse(response);

		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		address_Id = String.valueOf(addressId);
		System.out.println(address_Id);

	}

	public void updateUserAddress() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(address_Id, "Hari",
				"Kannan", "9944152058", "AK", stateIdNum, cityIdNum, 101, "600095", "CHennai", "Home");
		addPayload(updateUserAddress_Input_Pojo);

		Response response = getRequest("PUT", "/updateUserAddress");

		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		String message = updateUserAddress_Output_Pojo.getMessage();
		System.out.println(message);

	}

	public void deleteAddress() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(address_Id);
		addPayload(deleteAddress_Input_Pojo);
		Response response = getRequest("DELETE", "/deleteAddress");
		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);
		String message = deleteAddress_Output_Pojo.getMessage();
		System.out.println(message);

	}

	public void changeProfilePic() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "multipart/form-data");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		addPayload("profile_picture",
				new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Data\\Test.jpg"));

		Response response = getRequest("POST", "/changeProfilePic");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		String resBodyAsPrettyString = getResBodyAsPrettyString(response);
		System.out.println(resBodyAsPrettyString);

	}

	public static void main(String[] args) {
		ApiLogin apiLogin = new ApiLogin();
		apiLogin.login();
//		apiLogin.getStateList();
//		apiLogin.getCityList();
//		apiLogin.addUserAddress();
//		apiLogin.updateUserAddress();
//		apiLogin.deleteAddress();
		apiLogin.changeProfilePic();
	}

}
