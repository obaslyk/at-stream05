package theme4;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class Task4_4 {

    // 4 Метод, который будет создавать один товар через эндпоинт POST /goods/add и проверять,
    // что GET /goods/list вернул его в списке через AssertJ

    private static final String BASE_URL = "http://localhost:8080";

    String goodName = "Книга_" + new Random().nextInt(100);
    Integer goodId = null;

    @Test
    void testCreateGoodAndCheckListAssertJ() {

        // POST /goods/add - добавляем товар
        Response createResponse = given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .contentType(ContentType.JSON)
                .body(String.format("{\"name\": \"%s\", \"price\": 150.5}", goodName))
                .when()
                .post("/goods/add")
                .then()
                .log().all()
                .extract().response();

        // Забираем id созданного товара
        goodId = createResponse.jsonPath().getInt("data.id");

        // Проверяем статус-код ответа
        assertThat(createResponse.statusCode())
                .as("Код ответа добавления товара")
                .isEqualTo(200);

        // GET /goods/list - получаем список и проверяем есть ли в нем товар с таким id
        Response getListResponse = given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .extract().response(); // Сохраняем ответ в переменную

        // Проверяем статус-код ответа
        assertThat(getListResponse.statusCode())
                .as("Код ответа получения списка товаров")
                .isEqualTo(200);

        // Достаем список товаров из ответа
        List<String> actualGoodNames = getListResponse.jsonPath().getList("goods.name");

        // Проверки через AssertJ
        assertThat(actualGoodNames)
                .as("Список товаров должен содержать созданный товар")
                .isNotEmpty() //  Проверяем, что список не пустой
                .contains(goodName); //  Проверяем, что в списке есть созданный товар


        // DELETE /goods/{id} - удаляем товар после теста
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .pathParam("id", goodId)
                .when()
                .delete("/goods/{id}")
                .then()
                .log().all()
                .statusCode(200);
    }

}