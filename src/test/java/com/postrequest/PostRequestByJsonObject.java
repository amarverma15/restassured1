package com.postrequest;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;

import io.restassured.http.ContentType;

public class PostRequestByJsonObject {

	public static void main(String[] args) {
		
		JSONObject jobj = new JSONObject();
		
		jobj.put("CreatedBy","amar");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		jobj.put("projectName", "spacejet");
		
		given().contentType(ContentType.JSON).body(jobj.toJSONString()).when().post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	}
}
