package requestchaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployeePojo;
import pojoclass.utility.ProjectPojo;

public class AddEmployeeToProjectTest {

	@Test
	public void addEmployeeToProject() {
		
		Random random = new Random();
		int rnum = random.nextInt(2000);
		
		
		/*  Create object for pojo class*/
		// API-1 add a project in server
		ProjectPojo pobj = new ProjectPojo("spacejet"+rnum,"Created","amar",10);
		
		Response resp = given().contentType(ContentType.JSON).body(pobj).when().post("http://49.249.29.4:8091/addProject");
		resp.then().assertThat().statusCode(201).log().all();
		
		// Capture the data or projectName from response
		String projectName = resp.jsonPath().get("projectName");
		System.out.println(projectName);
		
		/*String designation, String dob, String email, String empName, double experience,
				String mobileNo, String project, String role, String username*/
		
		
		EmployeePojo empobj = new EmployeePojo("Architect", "24/12/1992", "amar"+rnum+"@gmail.com", "user"+rnum, 10, 
				"9876543215", projectName, "ROLE_EMPLOYEE", "user"+rnum);
		
//		Response empResp = given()
//			    .contentType(ContentType.JSON)
//			    .body(empobj)
//			    .when()
//			    .post("http://49.249.29.4:8091/employees");
//
//			empResp.then().log().all();
//
//			System.out.println("Status Code: " + empResp.getStatusCode());
//			System.out.println("Response Body: " + empResp.getBody().asString());
		given().contentType(ContentType.JSON).body(empobj).when().post("http://49.249.29.4:8091/employees")
		.then().assertThat().statusCode(201).log().all();
		
		
	}
}
