package com.authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class BearerTokenAuth {

	@Test
	
	public void bearerTokenAuth() {
		
		given()
		.auth().oauth2("sssssssssssssssssssssssssssssss").log().all()
		.when().get("http://49.249.29.4:8091/projects")
		.then().log().all();
		
	}
}