package ninzahrm.project;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.restassured.generic.webdriverutility.JavaUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployeePojo;
import pojoclass.utility.ProjectPojo;

public class AddEmployeeToProject {

	@Test
	public void addEmployeeToProject() {
		
		
		
		String projectName = "spacejet"+JavaUtility.getRandomNumber();
		String userName = "amar"+JavaUtility.getRandomNumber();
		/*  Create object for POJO class*/
		// API-1 add a project in server
		ProjectPojo pobj = new ProjectPojo(projectName,"Created","amar",10);
		
		given().contentType(ContentType.JSON).body(pobj).when().post("http://49.249.29.4:8091/addProject").
		then().log().all();
		
		// Add Employee to Project
		EmployeePojo empobj = new EmployeePojo("Architect", "24/12/1992", userName+"@gmail.com", userName, 10, 
				"9876543215", projectName, "ROLE_EMPLOYEE", userName);

		given().contentType(ContentType.JSON).body(empobj).when().post("http://49.249.29.4:8091/employees")
		.then().assertThat().statusCode(201)
		.contentType(ContentType.JSON)
		.time(Matchers.lessThan(3000L)).
		log().all();
		
		/* Verify the projectName in database  layer */
	       /* Driver driverRef = new Driver();
	        DriverManager.registerDriver(driverRef);
	        Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
	        ResultSet result = con.createStatement().executeQuery("select * from employee");
	        while(result.next()) {
	            if(result.getString(5).equals(userName)){
	            flag = true;
	            break;
	        }
	        con.close();
	        
	        Assert.assertTrue(false, "Employee in DB is not verified");
	        */
		
	}
}
