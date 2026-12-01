package theme4;

import endpoints.GoodsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PatchGoodTest {

    private static final String BASE_URL = "http://localhost:8080";

    // сДобавляем товар
    private int createTestGood(String name) {
        Response response = GoodsApi.addGood(name, 100.0);
        response.then().statusCode(200); // проверяем, что успешно добавлен
        return response.jsonPath().getInt("data.id");
    }

    @Test
    @DisplayName("PATCH /goods/{id} - Успешное обновление (200)")
    void testPatchGoodSuccess() {
        // Добавляем товар
        String oldName = "Имя_" + new Random().nextInt(100);
        int goodId = createTestGood(oldName);

        // Меняем название товара
        String newName = "Имя_" + new Random().nextInt(100);

        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .contentType(io.restassured.http.ContentType.JSON)
                .pathParam("id", goodId)
                .body(String.format(java.util.Locale.US, "{\"name\": \"%s\", \"price\": 200.5}", newName))
                .when()
                .patch("/goods/{id}")
                .then()
                .log().all()
                .statusCode(200);

        // Проверяем, что имя изменилось
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .pathParam("id", goodId)
                .when()
                .get("/goods/{id}")
                .then()
                .statusCode(200)
                .body("name", equalTo(newName)); // Проверяем новое имя
//                .body("price", equalTo(200.5f)); // Проверяем новую цену

        // удаление товара
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .pathParam("id", goodId)
                .when()
                .delete("/goods/{id}");
    }

    @Test
    @DisplayName("PATCH /goods/{id} - Товар не найден (404)")
    void testPatchGoodNotFound() {
        int nonExistentId = 999999;

        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .contentType(io.restassured.http.ContentType.JSON)
                .pathParam("id", nonExistentId)
                .body("{\"name\": \"AnyName\", \"price\": 10.0}")
                .when()
                .patch("/goods/{id}")
                .then()
                .log().all()
                .statusCode(404); // Проверяем 404 Not Found
    }
}