package theme4;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;

public class Task4_2 {

    // 2 Метод с использованием RequestSpecification

    private RequestSpecification basicRQ = new RequestSpecBuilder()
            .setBaseUri("http://localhost:8080")
            .log(LogDetail.ALL)
            .setContentType(ContentType.JSON)
            .addQueryParam("page", 0)
            .build();

    @Test
    void testGetGoodsList2() {
        given()
                .spec(basicRQ) // Подключаем наши общие настройки
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200)
                .body("goods", empty()); // Проверяем, что массив в поле goods пустой
    }
}
