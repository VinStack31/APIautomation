package UserManagement;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class Dataprovider {

    // 1. Create DataProvider
    @DataProvider(name = "userIds")
    public Object[][] getUserIds(){
        return new Object[][]{
                {1},
                {2},
                {3}
        };
    }

    // 2. Use DataProvider in Test
    @Test(dataProvider = "userIds")
    public void getUserById(int userId){

        given()
                .baseUri("https://reqres.in")
                .pathParam("id", userId)

                .when()
                .get("/api/users/{id}")

                .then()
                .statusCode(200)
                .body("data.id", equalTo(userId))
                .log().all();

    }
}
