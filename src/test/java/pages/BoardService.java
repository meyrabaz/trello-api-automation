package pages;

import config.ConfigReader;
import model.BoardCreateRequest;

import static io.restassured.RestAssured.*;

public class BoardService {

    public String createBoard(BoardCreateRequest request) {

        return given()
                .queryParam("name", request.getName())
                .queryParam("desc", request.getDesc())
                .queryParam("defaultLists", request.isDefaultLists())
                .queryParam("prefs_permissionLevel", request.getPrefs_permissionLevel())
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .post("/boards")
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }

    public String getFirstListId(String boardId) {

        return given()
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .get("/boards/" + boardId + "/lists")
                .then()
                .statusCode(200)
                .extract()
                .path("[0].id");
    }

    public void deleteBoard(String boardId) {

        given()
                .queryParam("key", ConfigReader.get("apiKey"))
                .queryParam("token", ConfigReader.get("token"))
                .when()
                .delete("/boards/" + boardId)
                .then()
                .statusCode(200);
    }
}
