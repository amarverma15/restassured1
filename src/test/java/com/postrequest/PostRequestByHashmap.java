package com.postrequest;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import io.restassured.http.ContentType;

public class PostRequestByHashmap {

	public static void main(String[] args) {
		
		HashMap<String, Object> map = new HashMap<>();
		
		map.put("CreatedBy","amar");
		map.put("status", "Created");
		map.put("teamSize", 10);
		map.put("projectName", "spacejet1");
		
		given().contentType(ContentType.JSON).body(map).when().post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	}
}
