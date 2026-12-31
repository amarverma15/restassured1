package ddt;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.restassured.generic.fileutility.ExcelUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class AddMultipleProjectByExcelTest {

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
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		
		ExcelUtility eutil= new ExcelUtility();
		int count = eutil.getRowCount("project");
		
		Object[][] objarr= new Object[count][2];
		for(int i=0; i<count; i++) {
			objarr[i][0]= eutil.getDataFromExcel("project", i+1, 0);
			objarr[i][1]= eutil.getDataFromExcel("project", i+1, 1);
		}
		return objarr;
		
	}
}
