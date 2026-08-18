package UserManagement;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HeaderwithMap {

    @Test
    public void headerwithmapex(){

        Map<String , String> headers = new HashMap<>();
        headers.put("content-type","application/json");
        headers.put("Authorization", "Bearer <your_token_here>");

        given()
                .headers(headers)
                .when().get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200);

    }
}
