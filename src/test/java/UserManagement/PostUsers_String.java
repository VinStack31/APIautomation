package UserManagement;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUsers_String {

    @Test
    public void validPostwithString() {

        Response response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "YOUR_API_KEY_HERE")   // ← Add this line
                .body("{\"Name\":\"Vinay\",\"Roll_No\":\"215\"}")
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), 201);
        System.out.println("Executed Successfully");
        System.out.println("Response Body: " + response.asString());
    }
}