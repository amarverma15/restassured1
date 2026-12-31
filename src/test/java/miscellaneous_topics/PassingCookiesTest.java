package miscellaneous_topics;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class PassingCookiesTest {
    @Test
    public void passCookiesInHeaderTest() {
        given()
            .cookie("username", "deepak")
            .log().all()
        .when()
            .get("http://49.249.28.218:8091/project/NH_PROJ_4271")
        .then()
            .log().all();
    }
}
