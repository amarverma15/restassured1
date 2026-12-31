package com.crudoperation;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ReadTest {

	@Test
	
	public void getDataFromServer() {
		
		Response response = RestAssured.get("http://49.249.29.4:8091/projects");
		
		//System.out.println(response.prettyPrint());
		
		response.then().assertThat().statusCode(200);
		
		response.then().log().all();
	}
}
