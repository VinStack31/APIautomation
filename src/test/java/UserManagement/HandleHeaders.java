package UserManagement;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HandleHeaders {

    @Test
    public void testGetUserListWithHeader() {

        Response response = given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                // .header("x-api-key", "YOUR_KEY")   // Uncomment if needed
                .when()
                .get("https://reqres.in/api/users?page=2")   // Full URL for now
                .then()
                .statusCode(200)
                .extract().response();

        response.prettyPrint();

        System.out.println("Test Passed Successfully");
    }

}
