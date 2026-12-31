package typesofparameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class FormParameterTest {

	@Test
	
	public void formParameter() {
		
		given()
		.formParam("teamSize", 13)
		.when().post("http://49.249.29.4:8091/projects").then().log().all();
		
	}
}
