package com.crudoperation;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PartialUpdateTest {

	@Test
	
	public void partialUpdateDataToServer() {
		
		JSONObject jobj = new JSONObject();
		
		
		jobj.put("projectName", "ammie1715");
	
		
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj.toJSONString());
		Response response = req.patch("http://49.249.29.4:8091/projects/TY_PROJ_2573");
		
		response.then().log().all();
		
		response.then().assertThat().statusCode(200);
	
	}
}