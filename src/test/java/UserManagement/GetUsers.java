package UserManagement;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUsers {


    @Test
    public void GetuserData(){

        given().
        when().get("https://jsonplaceholder.typicode.com/users").
        then().
         assertThat().statusCode(200);
    }
}
