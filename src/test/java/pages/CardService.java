package pages;

import config.ConfigReader;

import static io.restassured.RestAssured.*;

public class CardService {

    public String createCard(String listId, String name) {

        return given()
                .queryParam("idList", listId)
                .queryParam("name", name)
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .post("/cards")
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }

    public void updateCard(String cardId, String newName) {

        given()
                .queryParam("name", newName)
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .put("/cards/" + cardId)
                .then()
                .statusCode(200);
    }

    public void deleteCard(String cardId) {

        given()
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .delete("/cards/" + cardId)
                .then()
                .statusCode(200);
    }
}
