package responsevalidation;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyDataFromComplexJsonPathTest {

	@Test
	
	public void verifyDataFromComplexJsonPathTest() {
		
		Response resp = given().get("http://49.249.29.4:8091/projects1");
				resp.then().log().all();
		
		
		ArrayList<String> list = JsonPath.read(resp.asString(), "content[*].projectName");
		
		for(String data : list) {
			System.out.println(data);
			
	List<String> list1 = JsonPath.read(resp.asString(), "content[*].[?(@.projectName=='CloudBite_9622')].projectId");
			//System.out.println(list1);
			String actualProjectId=list1.get(0);
			Assert.assertEquals(actualProjectId, "TY_PROJ_1020");
			
			 
			
			// Extract FirstProjectId
			//DB Validation
			// Request Chaining
			
			
			
		}
	}
}