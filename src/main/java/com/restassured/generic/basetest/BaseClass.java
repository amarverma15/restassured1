package com.restassured.generic.basetest;

import java.io.IOException;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.restassured.databaseutility.DataBaseUtility;
import com.restassured.generic.fileutility.ExcelUtility;
import com.restassured.generic.fileutility.FileUtility;
import com.restassured.generic.webdriverutility.WebDriverUtility;
import com.restassured.objectrepository.LoginPage;

import io.restassured.authentication.AuthenticationScheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;


public class BaseClass {

	// Create Objects
	public WebDriver driver = null;
	public FileUtility fileutil = new FileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public ExcelUtility eutil = new ExcelUtility();
	public DataBaseUtility dutil = new DataBaseUtility();
	public RequestSpecification specReqObj;
	public RequestSpecification specResObj;
	
	@BeforeSuite(alwaysRun = true)
	public void configBS() throws Throwable {
		//dutil.connectToDB();
		
		RequestSpecBuilder builder = new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		//builder.setAuth(basic("username", "password"));
		//builder.addHeader("", "");
		builder.setBasePath(fileutil.readDataFromPropertiesFile("BASEUri"));
		specReqObj = builder.build();
		

        ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
        resBuilder.expectContentType(ContentType.JSON);
        specResObj = builder.build();
	}
/*
	private AuthenticationScheme basic(String string, String string2) {
		// TODO Auto-generated method stub
		return null;
	}

	// @Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	//public void configBC(@Optional("chrome")String BROWSER) throws IOException {

	public void configBC() throws IOException {
		String BROWSER = fileutil.readDataFromPropertiesFile("browser");

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
	}

	@BeforeMethod(alwaysRun = true)
	public void configBM() throws IOException {
		String URL = fileutil.readDataFromPropertiesFile("url");
		String USERNAME = fileutil.readDataFromPropertiesFile("username");
		String PASSWORD = fileutil.readDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
	}

	@AfterMethod(alwaysRun = true)
	public void configAM() {
		// Logout
		//HomePage hp2 = new HomePage(driver);
		//hp2.logout();
	}

	@AfterClass(alwaysRun = true)
	public void configAC() {
		// Close the browser
		driver.quit();
	}

	@AfterSuite(alwaysRun = true)
	public void configAS() {
		// close DB
		dutil.closeDbconnection();
//		// Report Backup
//		report.flush();
//	}
//}
	}*/
}