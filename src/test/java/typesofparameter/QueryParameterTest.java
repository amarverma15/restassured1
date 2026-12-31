package typesofparameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class QueryParameterTest {

	@Test
	
	public void queryParameter() {
		
		given()
		.queryParam("teamSize", 13)
		.when().get("http://49.249.29.4:8091/projects").then().log().all();
		
	}
}