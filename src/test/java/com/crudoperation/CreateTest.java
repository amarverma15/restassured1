package com.crudoperation;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CreateTest {

	@Test
	
	public void postDataToServer() {
		
		JSONObject jobj = new JSONObject();
		
		jobj.put("createdBy", "amar");
		jobj.put("projectName", "amar564");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj.toJSONString());
		Response response = req.post("http://49.249.29.4:8091/addProject");
		
		response.then().log().all();
		
		response.then().assertThat().statusCode(201);
	
	}
}