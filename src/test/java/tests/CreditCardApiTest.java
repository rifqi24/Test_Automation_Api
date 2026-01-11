package tests;

import client.CreditCardClient;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import utils.BaseTest;

import static org.hamcrest.Matchers.*;

@Epic("Faker API")
@Feature("Credit Card API")
public class CreditCardApiTest extends BaseTest {

    private final CreditCardClient creditCardClient = new CreditCardClient();

    @Test
    @Story("Get single credit card")
    @Severity(SeverityLevel.CRITICAL)
    void shouldReturnSingleCreditCard() {
        Response response = creditCardClient.getCreditCards(1);
        // Attach response body ke Allure report
        Allure.addAttachment("Response Body", "application/json", response.getBody().asPrettyString(), ".json");

        response.then()
                .statusCode(200)
                .body("status", equalTo("OK"))
                .body("data.size()", equalTo(1))
                .body("data[0].type", notNullValue())
                .body("data[0].number", notNullValue())
                .body("data[0].expiration", notNullValue())
                .body("data[0].owner", notNullValue());
    }

    @Test
    @Story("Get multiple credit cards")
    @Severity(SeverityLevel.NORMAL)
    void shouldReturnMultipleCreditCards() {
        Response response = creditCardClient.getCreditCards(3);
        Allure.addAttachment("Response Body", "application/json", response.getBody().asPrettyString(), ".json");

        // Assert response
        response.then()
                .statusCode(200)
                .body("data.size()", equalTo(3));
    }
}
