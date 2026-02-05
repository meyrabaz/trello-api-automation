package base;

import static io.restassured.RestAssured.*;

public class BaseTest {

    public BaseTest() {
        baseURI = "https://api.trello.com/1";
    }
}
