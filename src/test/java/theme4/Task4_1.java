package theme4;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;

public class Task4_1 {

    // 1 Метод с использованием given(), when(), then()

    private static final String BASE_URL = "http://localhost:8080"; // Базовый URL стенда

    @Test
    void testGetGoodsList1() {
        given() // Настраиваем запрос - что дано
                .baseUri(BASE_URL) // Базовый адрес API
                .contentType(ContentType.JSON)

                .when() //Когда происходит это действие
                .get("/goods/list") // Отправляем GET запрос

                .then() // Тогда должно быть это
                .log().all()
                .statusCode(200)  // Проверяем код ответа
                .body("goods", empty()); // Проверяем, что тело ответа пустое (пустой массив)
    }
}
