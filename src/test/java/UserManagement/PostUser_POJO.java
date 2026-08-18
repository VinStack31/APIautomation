package UserManagement;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.Postrequestbody;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUser_POJO {

    @Test
    public void createuserusingPojo(){

        // 1. Create POJO object
        Postrequestbody p1 = new Postrequestbody();
        p1.setFirstName("Vinay");
        p1.setLastName("Bhosale");
        p1.setAge(25);

        // 2. Send POST request using POJO

        Response response = given()
                .header("Content-Type", "application/json")
                .body(p1)
                .when()
                .post("https://dummyjson.com/users/add")
                .then()
                .extract()
                .response();

        assertEquals(response.getStatusCode(),201);
        System.out.println("User created successfully using POJO!");
    }


}
