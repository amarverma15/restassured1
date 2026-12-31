package com.postrequest;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.utility.ProjectPojo;

public class PostRequestByPojoClassTest {

	@Test
	public void postDataToServer() {
		
		Random random = new Random();
		int rnum = random.nextInt(2000);
		/*  Create object for pojo class*/
		ProjectPojo pobj = new ProjectPojo("spacejet"+rnum,"Created","amar",10);
		given().contentType(ContentType.JSON).body(pobj).when().post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	}
}