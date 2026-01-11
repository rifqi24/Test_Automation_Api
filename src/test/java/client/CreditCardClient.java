package client;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CreditCardClient {

    private static final String CREDIT_CARDS_ENDPOINT = "/api/v2/creditCards";

    public Response getCreditCards(int quantity) {
        return given()
                .queryParam("_quantity", quantity)
                .when()
                .get(CREDIT_CARDS_ENDPOINT);
    }
}
