package UserManagement;

import io.opentelemetry.api.trace.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUsers_String_Example2 {
    @Test
    public void createUserWithStringBody() {

        // Request Body as String
        String requestBody = "{\"firstName\":\"Rahul\",\"lastName\":\"Sharma\",\"age\":28}";

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .log().all()                          // Print Request
                .when()
                .post("https://dummyjson.com/users/add")
                .then()
                .log().all()                          // Print Response
                .extract()
                .response();

        // Assertion
        assertEquals(response.getStatusCode(), 201);

        System.out.println("Status Code : " + response.getStatusCode());
        System.out.println("Response Body : " + response.asString());
    }

    @Test
    public void validatePutwithString(){

        Response response = given()
                .header("Content-Type","application/json")
                .body("{\n  \"id\": 1,\n  \"name\": \"Vinay Bhosale Updated\",\n  \"username\": \"vinay456\",\n  \"email\": \"vinayupdated@example.com\",\n  \"address\": {\n    \"street\": \"College Road\",\n    \"city\": \"Satara\",\n    \"zipcode\": \"415001\"\n  },\n  \"phone\": \"9999999999\",\n  \"website\": \"vinayupdate.com\"\n}")
                .when()
                .put("https://jsonplaceholder.typicode.com/users/1");
//        assertEquals(response.getStatusCode(), StatusCode.SUCCESS);
        System.out.println("Execute Successfully");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePatchwithString(){

        Response response = given()
                .header("Content-Type","application/json")
                .body("{\n  \"id\": 1,\n  \"name\": \"Rohan Bhosale Updated\",\n  \"username\": \"rohan0420\",\n  \"email\": \"rohan@example.com\",\n  \"address\": {\n    \"street\": \"College Road\",\n    \"city\": \"Satara\",\n    \"zipcode\": \"415001\"\n  },\n  \"phone\": \"9999999999\",\n  \"website\": \"vinayupdate.com\"\n}")
                .when()
                .patch("https://jsonplaceholder.typicode.com/users/1");
//        assertEquals(response.getStatusCode(), StatusCode.SUCCESS);
        System.out.println("Execute Successfully");
        System.out.println(response.getBody().asString());
    }
}
