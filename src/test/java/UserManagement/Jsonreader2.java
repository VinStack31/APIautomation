package UserManagement;

import io.restassured.response.Response;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import utils.Jsonreader;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class Jsonreader2 {

    @Test
    public void validwithTestDataFromJson() throws IOException, ParseException {

        String username = Jsonreader.getTestData("username");
        String password = Jsonreader.getTestData("password");

        System.out.println(username + " : " + password);

        Response resp = given()
                .auth()
                .basic(username, password)
                .when()
                .get("https://postman-echo.com/basic-auth");

        int actualStatuscode = resp.statusCode();

        assertEquals(actualStatuscode, 200);

        System.out.println("validwithTestDataFromJson executed successfully");
    }
}