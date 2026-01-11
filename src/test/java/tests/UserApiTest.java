package tests;

import client.UserClient;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import utils.BaseTest;

import static org.hamcrest.Matchers.*;

@Epic("Faker API")
@Feature("User API")
public class UserApiTest extends BaseTest {

    private final UserClient userClient = new UserClient();

    @Test
    @Story("Get single user")
    @Severity(SeverityLevel.CRITICAL)
    void shouldReturnSingleUser() {

        Response response = userClient.getUsers(1);
        Allure.addAttachment("Response Body for quantity=1", "application/json", response.getBody().asPrettyString(), ".json");

        response.then()
                .statusCode(200)
                .body("status", equalTo("OK"))
                .body("total", equalTo(1))
                .body("data.size()", equalTo(1))
                .body("data[0].email", containsString("@"));
    }

    @Test
    @Story("Boundary quantity zero")
    @Severity(SeverityLevel.MINOR)
    void shouldReturnDefaultUsersWhenQuantityZero() {
        Response response = userClient.getUsers(0);

        Allure.addAttachment("Response Body for quantity=0", "application/json", response.getBody().asPrettyString(), ".json");

        response.then()
                .statusCode(200)
                .body("data.size()", equalTo(10)); // sesuai default FakerAPI
    }
}
