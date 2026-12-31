package com.authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.restassured.generic.fileutility.FileUtility;

import io.restassured.response.Response;

public class Auth2 {

	@Test
	
	public void bearerTokenAuth() {
		
		
	
		Response resp = given()
		.formParam("client-id", "ninza-client")
		.formParam("client-secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
		.formParam("grant-type", "client-credentials")
		//.auth().oauth2("sssssssssssssssssssssssssssssss").log().all()
		.when().post("http://49.249.29.4:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp.then().log().all();
		
		// capture the token from response
		String token = resp.jsonPath().getString("access_token");
		given().auth().oauth2("http://49.249.29.5:8091/projects")
		.then().log().all();
	}
}