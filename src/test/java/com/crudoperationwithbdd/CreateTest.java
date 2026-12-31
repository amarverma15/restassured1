package com.crudoperationwithbdd;

import org.json.simple.JSONObject;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateTest {

	@Test
	
	public void postDataToServer() {
		
		JSONObject jobj = new JSONObject();
		
		jobj.put("createdBy", "amar");
		jobj.put("projectName", "amar999");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		
		given().contentType(ContentType.JSON).body(jobj.toJSONString()).when().post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	
	}
}