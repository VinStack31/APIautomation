package UserManagement;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertEquals;

public class BasicAuth {

    @Test
    public void validateResponseBodyGetBasicAuth() {
        Response response = given()
                .auth()
                .basic("postman", "password")
                .when().get("https://postman-echo.com/basic-auth");

        int actualstatuscode = response.statusCode();
        assertEquals(actualstatuscode, 200);
        System.out.println(response.body().asString());
    }

    public class DigestAuth {

        @Test
        public void validateResponseBodyGetDigestAuth() {
            Response response = given()
                    .auth()
                    .digest("postman", "password")
                    .when().get("https://postman-echo.com/digest-auth");

            int actualstatuscode = response.statusCode();
            assertEquals(actualstatuscode, 200);
            System.out.println(response.body().asString());
        }
    }
}
