package com.crudoperation;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteTest {

	@Test
	
	public void DeleteDataFromServer() {
		
		Response response = RestAssured.delete("http://49.249.29.4:8091/projects/TY_PROJ_1007");
		
		//System.out.println(response.prettyPrint());
		
		response.then().assertThat().statusCode(204);
		
		response.then().log().all();
	}
}