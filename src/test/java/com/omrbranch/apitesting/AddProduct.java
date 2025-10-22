package com.omrbranch.apitesting;


import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.addproductlist.AddProductList_Input_Pojo;
import com.omrbranch.pojo.addproductlist.AddProductList_Output_Pojo;
import com.omrbranch.pojo.getcategory.Category;
import com.omrbranch.pojo.getcategory.CategoryList_Output_Pojo;
import com.omrbranch.pojo.getcategory.ChildCatList;
import com.omrbranch.pojo.getproductlist.Option;
import com.omrbranch.pojo.getproductlist.ProducList_Output_Pojo;
import com.omrbranch.pojo.getproductlist.ProductList;
import com.omrbranch.pojo.getproductlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.getproductlist.Variation;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;


public class AddProduct extends BaseClass {
	
	
		String logtoken;
		String categoryId;
		String ProductID;
		String variationId;
		
		
		
		public void addProductList() {
			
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
			
			AddProductList_Input_Pojo addProductList_Input_Pojo=new AddProductList_Input_Pojo("36", "52", "plus");
			addPayload(addProductList_Input_Pojo);
			
			Response response = getRequest("POST", "/addToCart");
			int statusCode = getStatusCode(response);
			System.out.println(statusCode);
			
			AddProductList_Output_Pojo addProductList_Output_Pojo = response.as(AddProductList_Output_Pojo.class);
			String message = addProductList_Output_Pojo.getMessage();
			
			System.out.println(message);
			
			
			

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

		public static void main(String[] args) {
			AddProduct addProduct = new AddProduct();
			addProduct.login();
			addProduct.getCategoryList();
			addProduct.getProductList();
			addProduct.addProductList();

		}

	}

	
	
