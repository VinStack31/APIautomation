package UserManagement;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

public class PrintData_Console {

    @BeforeClass
    public void Setup(){
        RestAssured.baseURI = "https://dummyjson.com";
    }

    @Test
    public void ConsoleAllData(){
        Response response = given()
                .pathParam("id", 1)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(200)
                .extract().response();

        // ====================== PRINT RESPONSE ======================
        System.out.println("=== DummyJSON Single User Response ===");
        response.prettyPrint();               // Pretty formatted output
        // ============================================================

        // Assertions
        response.then().body("id", is(1));
        response.then().body("firstName", is("Emily"));
        response.then().body("lastName", is("Johnson"));
        response.then().body("email", is("emily.johnson@x.dummyjson.com"));
        response.then().body("age", is(29));
        response.then().body("gender", is("female"));
        response.then().body("role", is("admin"));
    }
}
