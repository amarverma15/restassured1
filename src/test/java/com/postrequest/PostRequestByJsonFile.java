package com.postrequest;

import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.http.ContentType;

public class PostRequestByJsonFile {
	
	public static void main(String[] args) {
		
		File file = new File("./project.json");
		given().contentType(ContentType.JSON).body(file).when().post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	}

}
