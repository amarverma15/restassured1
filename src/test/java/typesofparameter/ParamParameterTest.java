package typesofparameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class ParamParameterTest {

	@Test
	
	public void paramParameter() {
		
		given()
		.param("teamSize", 13)
		.when().get("http://49.249.29.4:8091/projects").then().log().all();
		
	}
}
