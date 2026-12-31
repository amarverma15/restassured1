package ninzahrm.project;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.restassured.constants.endpoints.Iendpoint;
import com.restassured.generic.basetest.BaseClass;
import com.restassured.generic.fileutility.FileUtility;
import com.restassured.generic.webdriverutility.JavaUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.ResponseSpecification;
import pojoclass.utility.ProjectPojo;

public class ProjectTest extends BaseClass{

	FileUtility flib = new FileUtility();
	
	ProjectPojo pobj;
	@Test
	
	public void createProject() throws SQLException, IOException {
		

		/* First do static import by typing RestyAssured and putting static .* in import*/
		String baseUrl= flib.readDataFromPropertiesFile("BASEUri");
		String expectedmsg = "Successfully Added";
		String projectName = "spacejet"+JavaUtility.getRandomNumber();
		
		/*  Create object for pojo class*/
		 pobj = new ProjectPojo(projectName,"Created","amar",10);
		
		/* Verify the projectName in API layer */
		Response resp = given().spec(specReqObj).body(pobj).when().post(Iendpoint.ADD_PROJECT);
				
				//contentType(ContentType.JSON).body(pobj).when().post(baseUrl+Iendpoint.ADD_PROJECT);
		
		resp.then().assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000L))
		//.spec((specReqObj)
		.log().all();
		
		String actualmsg = resp.jsonPath().get("msg");
		Assert.assertEquals(actualmsg, expectedmsg);
		
		/* Verify the projectName in database  layer */
       /* Driver driverRef = new Driver();
        DriverManager.registerDriver(driverRef);
        Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
        ResultSet result = con.createStatement().executeQuery("select * from project");
        while(result.next()) {
               if(result.getString(5).equals(projectName)){
	            flag = true;
	            break;
        }
        con.close();
        
        Assert.assertTrue(false, "Project in DB is not verified");
        */
	}
	
	@Test(dependsOnMethods = "createProject")
	
	public void createDuplicateProject() throws IOException {
		String baseUrl= flib.readDataFromPropertiesFile("BASEUri");
		given().
		spec(specReqObj).
		body(pobj).
		when().post(Iendpoint.ADD_PROJECT)
		.then()
		//.spec((specResObj)
		.assertThat().statusCode(409)
		.log().all();
		
	}
}
