package theme4;

import endpoints.GoodsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class AddGoodTest {

    @Test
    @DisplayName("POST /goods/add - Успешное создание (200)")
    void testAddGoodSuccess() {
        String uniqueName = "Тестовый_Товар_" + System.currentTimeMillis();

        // Вызываем метод добавления товара из GoodsApi
        Response response = GoodsApi.addGood(uniqueName, 150.5);

        // Проверяем ответ
        response.then()
                .log().all()
                .statusCode(200)
                .body("message", equalTo("success"))
                .body("data.id", notNullValue());
    }

    @Test
    @DisplayName("POST /goods/add - Ошибка при отсутствии имени (400)")
    void testAddGoodWithoutName() {
        // Делаем без поля name, чтобы получить 400
        io.restassured.RestAssured.given()
                .baseUri("http://localhost:8080")
                .auth().basic("admin", "secret123")
                .contentType(io.restassured.http.ContentType.JSON)
                .body("{\"price\": 150.5}") // Нет поля name
                .when()
                .post("/goods/add")
                .then()
                .log().all()
                .statusCode(400); // Ожидаем 400 Bad Request
    }
}
