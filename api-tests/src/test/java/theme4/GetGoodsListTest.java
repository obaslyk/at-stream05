package theme4;

import endpoints.GoodsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.lessThanOrEqualTo;

public class GetGoodsListTest {

    private static final String BASE_URL = "http://localhost:8080";

    // Список для хранения ID добавленных товаров
    private List<Integer> createdIds = new ArrayList<>();

    @Test
    @DisplayName("GET /goods/list - Проверка пагинации (200)")
    void testGetGoodsListWithPagination() {
        // Добавление товаров
        Response resp1 = GoodsApi.addGood("Товар_1", 10.0);
        createdIds.add(resp1.jsonPath().getInt("data.id")); // id чтобы потом удалить товар

        Response resp2 = GoodsApi.addGood("Товар_2", 20.0);
        createdIds.add(resp2.jsonPath().getInt("data.id"));

        // Запрашиваем список: страница 0, размер страницы 5
        given()
                .baseUri(BASE_URL).auth().basic("admin", "secret123")
                .queryParam("page", 0)
                .queryParam("size", 5)
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200)
                .body("goods", hasSize(lessThanOrEqualTo(5)));
    }

    @Test
    @DisplayName("GET /goods/list - Запрос пустого списка (200)")
    void testGetGoodsListEmptyPage() {
        given()
                .baseUri(BASE_URL)
                .auth().basic("admin", "secret123")
                .queryParam("page", 99999)
                .queryParam("size", 10)
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200)
                .body("goods", empty());
    }

    // удаление товаров для очистки списка
    @AfterEach
    void tearDown() {
        for (Integer id : createdIds) {
            given()
                    .baseUri(BASE_URL)
                    .auth().basic("admin", "secret123")
                    .pathParam("id", id)
                    .when()
                    .delete("/goods/{id}")
                    .then()
                    .statusCode(200);
        }
        // Очищаем список
        createdIds.clear();
    }
}
