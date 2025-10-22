package com.omrbranch.apitesting;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omrbranch.pojo.Address;
import com.omrbranch.pojo.Employee;


public class EmployeeTest {
	
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		//1. mention the path of the json
		
		File file=new File("C:\\Workspaces\\Automation Testing\\ApiTesting\\src\\test\\resources\\Employee.json");
		
		//2. Create object for Object mapper class
		ObjectMapper mapper=new ObjectMapper();
		
		//3. pass the json file to fetch value
		Employee emp = mapper.readValue(file, Employee.class);
		
		
		String name = emp.getName();
		System.out.println(name); 
		
		String emailId = emp.getEmailId();
		System.out.println(emailId);
		
		long phoneNo = emp.getPhoneNo();
		System.out.println(phoneNo);
		
		Address address = emp.getAddress();
		System.out.println(address.getStreetName());
		System.out.println(address.getDistrictName());
		System.out.println(address.getStateName());
		System.out.println(address.getPinCode());
			
		
		
		
		
		
		
		
		
		
		
	}
	
	

}
