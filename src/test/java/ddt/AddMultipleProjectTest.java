package ddt;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class AddMultipleProjectTest {

	@Test(dataProvider = "getData")
	
	public void addMultipleProject(String pName, String status) {
		
		String reqBody = "{\r\n"
				+ "  \"createdBy\": \"amar\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		Response resp = given().contentType(ContentType.JSON).body(reqBody).when().post("http://49.249.29.4:8091/addProject");
		resp.then().assertThat().statusCode(201).log().all();
	}
	
	@DataProvider
	public Object[][] getData() {
		
		Object[][] objarr= new Object[3][2];
		objarr[0][0]="spacejet101";
		objarr[0][1]="Created";
		objarr[1][0]="spacejet102";
		objarr[1][1]="Created";
		objarr[2][0]="spacejet103";
		objarr[2][1]="Created";
		return objarr;
		
	}
}
