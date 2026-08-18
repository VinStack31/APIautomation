package UserManagement;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

public class ValidAllData_QueryParameter {

    @Test
    public void Setup(){
        RestAssured.baseURI = "https://dummyjson.com";
    }

    @Test
    public void testGetUsersWithQueryParameters(){
        Response response = given()
                .queryParam("limit",10)
                .queryParam("skip",0)
                .when().get("/users")
                .then().statusCode(200)
                .extract().response();

        // Assert total users returned
        response.then().body("users",hasSize(10));

        // Assert first user data (index 0)
        response.then().body("users[0].id",is(1));
        response.then().body("users[0].firstName",is("Emily"));
        response.then().body("users[0].lastName",is("Johnson"));
        response.then().body("users[0].lastName", is("Johnson"));
        response.then().body("users[0].email", is("emily.johnson@x.dummyjson.com"));
        response.then().body("users[0].image", is("https://dummyjson.com/icon/emilys/128"));
        response.then().body("users[0].age", is(29));
        response.then().body("users[0].gender", is("female"));
        response.then().body("users[0].role", is("admin"));
    }
}
