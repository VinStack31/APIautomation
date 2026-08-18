package UserManagement;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteMethod {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test(groups = {"SmokeSuites", "RegressionSuites"})
    public void testDeleteUserWithPathParam() {

        int userId = 5;

        given()
                .pathParam("id", userId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(200);

        System.out.println("User with ID " + userId + " deleted successfully");
    }
}
