package client;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String USERS_ENDPOINT = "/api/v2/users";

    public Response getUsers(int quantity) {
        return given()
                .queryParam("_quantity", quantity)
                .when()
                .get(USERS_ENDPOINT);
    }
}
