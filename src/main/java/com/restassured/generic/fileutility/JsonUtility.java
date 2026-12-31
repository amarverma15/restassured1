package com.restassured.generic.fileutility;

import java.io.FileReader;

import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import java.util.List;

import static io.restassured.RestAssured.given;

public class JsonUtility {
	static FileUtility fLib = new FileUtility();
	
	 /**
     * get the Jsondata from based on json complex xpath
     * @param resp
     * @param jsonXpath
     * @return
     */
    public String getDataOnJsonPath(Response resp, String jsonXpath) {
        List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
        return list.get(0).toString();
    }

    /**
     * get the xmldata from based on xml complex xpath
     * @param resp
     * @param xmlXpath
     * @return
     */
    public String getDataOnXpathPath(Response resp, String xmlXpath) {
        return resp.xmlPath().get(xmlXpath);
    }

    /**
     * @param resp
     * @param jsonXpath
     * @param expectedData
     * @return
     */
    public boolean VerifyDataOnJsonPath(Response resp, String jsonXpath, String expectedData) {
        List<String> list = JsonPath.read(resp.asString(), jsonXpath);
        boolean flag = false;
        for (String str : list) {
            if (str.equals(expectedData)) {
                System.out.println(expectedData + " is available==PASS");
                flag = true;
            }
        }
        if (flag == false) {
            System.out.println(expectedData + " is not available==FAIL");
        }
        return flag;
    }

    public String getAcessToken() throws IOException {
        Response resp = given()
                .formParam("client_id", fLib.readDataFromPropertiesFile("ClientID"))
                .formParam("client_secret", fLib.readDataFromPropertiesFile("ClientSecret"))
                .formParam("grant_type", "client_credentials")
        .when()
                .post("http://49.249.29.4:8180/auth/realms/ninza/protocol/openid-connect/token");
        resp.then()
                .log().all();

        // capture data from the response
        String token = resp.jsonPath().get("access_token");
        return token;
    }
    
   
    
    
    
    
    
//	public String getDataFromJsonFile(String key) throws IOException, ParseException {
//		FileReader fr = new FileReader("./src/test/resources/commondata.json");
//		JSONParser parser = new JSONParser();
//		Object obj = parser.parse(fr);
//		
//		JSONObject map = (JSONObject)obj;   // Down-casting
//		String data = (String)map.get(key);
//		return data;
//		
//	}
}