package typesofparameter;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class PathParameterTest {

	@Test
	
	public void pathParameter() {
		
		given()
		.pathParam("projectId", "TY_PROJ_2398")
		.when().get("http://49.249.29.4:8091/projects/{projectId}").then().log().all();
		
	}
}
