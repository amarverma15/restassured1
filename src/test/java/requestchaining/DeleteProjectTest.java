package requestchaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.ProjectPojo;

public class DeleteProjectTest {

	@Test
	public void deleteProject() {
		
		Random random = new Random();
		int rnum = random.nextInt(2000);
		
		
		/*  Create object for pojo class*/
		// API-1 add a project in server
		ProjectPojo pobj = new ProjectPojo("spacejet"+rnum,"Created","amar",10);
		
		Response resp = given().contentType(ContentType.JSON).body(pobj).when().post("http://49.249.29.4:8091/addProject");
		resp.then().assertThat().statusCode(201).log().all();
		
		// Capture the data or projectName from response
		String projectId = resp.jsonPath().get("projectId");
		System.out.println(projectId);
		
		// API-1 delete a project in server
		
		given().delete("http://49.249.29.4:8091/projects/"+projectId).then().log().all();
		
		
	}
}