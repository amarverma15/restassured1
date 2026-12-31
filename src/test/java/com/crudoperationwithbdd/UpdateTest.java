package com.crudoperationwithbdd;

import org.json.simple.JSONObject;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class UpdateTest {

	@Test
	
	public void putDataToServer() {
		
		JSONObject jobj = new JSONObject();
		
		jobj.put("createdBy", "amar");
		jobj.put("projectName", "amar8888");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		
		given().contentType(ContentType.JSON).body(jobj.toJSONString()).when().put("http://49.249.29.4:8091/projects/TY_PROJ_2605")
		.then().assertThat().statusCode(200).log().all();
	
	}
}