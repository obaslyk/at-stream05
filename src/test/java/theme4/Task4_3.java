package theme4;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Task4_3 {

    // 3 Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
    //что GET /goods/list вернул его в списке через встроенные проверки Rest Assured.

    private static final String BASE_URL = "http://localhost:8080";

    // Генерируем уникальное имя для товара
    String goodName = "Книга_" + new Random().nextInt(100);

    // Переменная для хранения ID созданного товара.
    // Изначально null, чтобы в @AfterEach знать, нужно ли что-то удалять.
    Integer goodId = null;

    @Test
    void testCreateGoodAndCheckList() {

        // POST /goods/add - создание товара
        Response createResponse = given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .contentType(ContentType.JSON)
                .body(String.format("{\"name\": \"%s\", \"price\": 150.5}", goodName))
                .when()
                .post("/goods/add")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response(); // Извлекаем ответ в объект Response, из него потом берем id

        // Забираем id созданного товара
        goodId = createResponse.jsonPath().getInt("data.id");

        // GET /goods/list - получаем список и проверяем есть ли в нем товар с таким id
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200)
                .body("goods", not(empty()))
                .body("goods.name", hasItem(goodName));


        // DELETE /goods/{id} - удаляем товар после теста
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .pathParam("id", goodId)
                .when()
                .delete("/goods/{id}") // Предполагаем, что эндпоинт удаления выглядит так
                .then()
                .log().all()
                .statusCode(200); // Ожидаем успешное удаление

    }
}
