package endpoints;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class GoodsApi {

    private static final String BASE_URL = "http://localhost:8080";

    // /goods/add добавление товара
    public static Response addGood(String name, double price) {
        return given()
                .log().all() // логирование запроса
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .contentType(io.restassured.http.ContentType.JSON)
                .body(String.format(java.util.Locale.US, "{\"name\": \"%s\", \"price\": %.2f}", name, price))
                .when()
                .post("/goods/add")
                .then()
                .log().all() //логирование ответа
                .extract().response();
    }
}