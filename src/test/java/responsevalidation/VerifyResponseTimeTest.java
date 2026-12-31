package responsevalidation;

import static io.restassured.RestAssured.given;

import java.util.concurrent.TimeUnit;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class VerifyResponseTimeTest {

	@Test
	
	public void verifyResponseTime() {
		
		Response resp = given().get("http://49.249.29.4:8091/projects");
		resp.then().log().all();
		
		long timeTaken = resp.time();
		long timeTakenSec = resp.timeIn(TimeUnit.SECONDS);
		System.out.println(timeTaken);
		System.out.println(timeTakenSec);
		
		resp.then().assertThat().time(Matchers.lessThan(1000L));
		resp.then().assertThat().time(Matchers.greaterThan(200L));
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(1000L)).and(Matchers.greaterThan(200L)));
		
	}
}