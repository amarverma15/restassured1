package com.crudoperationwithbdd;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteTest {

	@Test
	
	public void deleteDataFromServer() {
		
		
		given().delete("http://49.249.29.4:8091/projects/TY_PROJ_2605").
		then().assertThat().statusCode(204).log().all();
		
	}
}
