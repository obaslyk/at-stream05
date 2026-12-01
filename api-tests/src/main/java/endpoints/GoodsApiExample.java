package endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoodsApiExample {

    // Получение списка товаров
    public static Response getList() {
        // Используем наш Builder. getBaseRS() возвращает готовый RequestSpecification
        return RestApiBuilder.getBaseRS()
                .get(Urls.LIST); // Выполняем GET запрос по пути "/list"
    }


    // Добавление товара через объект DTO

    // Вспомогательная запись (Record) для передачи данных о товаре
    public record DTOGood(String name, double price) {}

    public static Response addGood(String name, double price) {
        return RestApiBuilder.getBaseRS()
                .contentType(ContentType.JSON)
                .body(new GoodsApiExample.DTOGood(name, price))
                .post(Urls.ADD) // Выполняем POST запрос
                .then()
                .log().all().extract().response();

    }


 /*   // Добавление товара через строку JSON
    public static Response addGood(String name, double price) {
        return RestApiBuilder.getBaseRS()
                // Формируем JSON-строку вручную через String.format
                // %s - подставит строку name, %.2f - подставит число с 2 знаками после запятой
                .contentType(ContentType.JSON)
                .body(String.format(Locale.US, "{\"name\": \"%s\", \"price\": %.2f}", name, price))
//                .body("{\"name\": \"Macbook\", \"price\": 1.0}") //  Жестко задаем строку для теста
                .post(Urls.ADD)
        .then()
        .log().all().extract().response();
    }*/

    public static Response deleteGood(int id) {
        return RestApiBuilder.getBaseRS()
                .pathParam("id", id)
                .delete("/{id}");
    }


}
