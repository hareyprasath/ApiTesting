package com.omrbranch.apitesting;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.addaddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addaddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Input_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.getcartitem.GetCartItem;
import com.omrbranch.pojo.getcartitem.GetCartItem_Output_Pojo;
import com.omrbranch.pojo.getcategory.Category;
import com.omrbranch.pojo.getcategory.CategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getcitylist.CityList_Input_Pojo;
import com.omrbranch.pojo.getcitylist.CityList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.Option;
import com.omrbranch.pojo.getproductlist.ProducList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.ProductList;
import com.omrbranch.pojo.getproductlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.getproductlist.Variation;
import com.omrbranch.pojo.getstatelist.DatumState;
import com.omrbranch.pojo.getstatelist.StateList_Output_Pojo;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class CreateOrderByCategory extends BaseClass {

	String stateIdText;
	String logtoken;
	int stateIdNum;
	int cityIdNum;
	String address_Id;
	String categoryId;
	String ProductID;
	String variationId;
	String CartIDText;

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

	public void getCategoryList() {
		initRestAssured();
		addHeader("accept", "application/json");
		Response response = getRequest("GET", "/categoryList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		ArrayList<Category> data = categoryList_Output_Pojo.getData();
		for (Category category : data) {
			String name = category.getName();
			if (name.equals("Grocery")) {
				ArrayList<ChildCatList> child_cat_list = category.getChild_cat_list();
				for (ChildCatList category2 : child_cat_list) {
					String catName = category2.getName();
					if (catName.equals("Fruit & Nuts")) {
						int catId = category2.getId();
						categoryId = String.valueOf(catId);
						System.out.println(catId);
					}

				}

			}

		}

	}

	public void getProductList() {

		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(categoryId, "0");
		addPayload(productList_Input_Pojo);

		Response response = getRequest("POST", "/productList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		ProducList_Output_Pojo producList_Output_Pojo = response.as(ProducList_Output_Pojo.class);
		ArrayList<ProductList> data = producList_Output_Pojo.getData();
		for (ProductList productList : data) {
			String name = productList.getName();
			if (name.equals("Nuts & Seeds - Raw Peanut")) {
				ArrayList<Variation> variations = productList.getVariations();

				for (Variation productList2 : variations) {
					String specifications = productList2.getSpecifications();
					if (specifications.equals("1 kg")) {
						ArrayList<Option> options = productList2.getOptions();
						for (Option productList3 : options) {
							int product_id = productList3.getProduct_id();
							ProductID = String.valueOf(product_id);
							int variation_id = productList3.getVariation_id();
							variationId = String.valueOf(variation_id);
							System.out.println("Product ID" + product_id);
							System.out.println("Variation ID" + variation_id);
							break;

						}

					}

				}
			}

		}

	}

	public void addProductList() { // add to cart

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

		AddProductList_Input_Pojo addProductList_Input_Pojo = new AddProductList_Input_Pojo("36", "52", "plus");
		addPayload(addProductList_Input_Pojo);

		Response response = getRequest("POST", "/addToCart");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		AddProductList_Output_Pojo addProductList_Output_Pojo = response.as(AddProductList_Output_Pojo.class);
		String message = addProductList_Output_Pojo.getMessage();

		System.out.println(message);

	}

	public void getCartItem() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
		Response response = getRequest("GET", "/getCartItems");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		GetCartItem_Output_Pojo getCartItem_Output_Pojo = response.as(GetCartItem_Output_Pojo.class);
		ArrayList<GetCartItem> data = getCartItem_Output_Pojo.getData();
		for (GetCartItem getCart : data) {
			int cart_id = getCart.getCart_id();
			CartIDText = String.valueOf(cart_id);
			System.out.println(cart_id);

		}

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
		getStatusCode(response);
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		address_Id = String.valueOf(addressId);
		System.out.println(address_Id);

	}

	public void setAddress() {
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
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(address_Id, CartIDText);
		addPayload(setAddress_Input_Pojo);

		Response response = getRequest("POST", "/setAddress");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String message = setAddress_Output_Pojo.getMessage();
		System.out.println(message);

	}

	public void createOrder() {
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
		CreateOrder_Input_Pojo createOrder_Input_Pojo = new CreateOrder_Input_Pojo("debit_card", "5555555555552222",
				"visa", "2027", "03", "236");
		addPayload(createOrder_Input_Pojo);

		Response response = getRequest("POST", "/createOrder");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		CreateOrder data = createOrder_Output_Pojo.getData();
		int order_no = data.getOrder_no();
		System.out.println(order_no);

	}

	public static void main(String[] args) {
		CreateOrderByCategory createOrderByCategory = new CreateOrderByCategory();
		createOrderByCategory.login();
		createOrderByCategory.getCategoryList();
		createOrderByCategory.getProductList();
		createOrderByCategory.addProductList();
		createOrderByCategory.getCartItem();
		createOrderByCategory.getStateList();
		createOrderByCategory.getCityList();
		createOrderByCategory.addUserAddress();
		createOrderByCategory.setAddress();
		createOrderByCategory.createOrder();

	}

}
