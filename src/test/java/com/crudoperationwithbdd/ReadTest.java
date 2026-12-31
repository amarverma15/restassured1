package com.crudoperationwithbdd;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class ReadTest {

	@Test
	
	public void getDataFromServer() {
		
		
		given().get("http://49.249.29.4:8091/projects").then().assertThat().statusCode(200).log().all();
		
		/**
		in with bdd object creation for Response no required
		 
		Response response = RestAssured.get("http://49.249.29.4:8091/projects");
		
		response.then().assertThat().statusCode(200);
		
		response.then().log().all();**/
		
	}
}
