package com.crudoperation;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UpdateTest {

	@Test
	
	public void updateDataToServer() {
		
		JSONObject jobj = new JSONObject();
		
		jobj.put("createdBy", "amar");
		jobj.put("projectName", "ammie");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj.toJSONString());
		Response response = req.put("http://49.249.29.4:8091/projects/TY_PROJ_2573");
		
		response.then().log().all();
		
		response.then().assertThat().statusCode(200);
	
	}
}