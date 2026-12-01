import assertion.BasicApiAssert;
import endpoints.GoodsApiExample;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class ApiTest {

    @Test
    void simpleTest() {
        // Отправляем POST-запрос на добавление товара "Macbook Кабачок" с ценой 1.0
//        Response response = GoodsApi.addGood("Macbook 'Кабачок1'", 1.0f);
        Response response = GoodsApiExample.addGood("Macbook 'Кабачок' " + new Random().nextInt(100, 999), 1.0f);
        response.prettyPrint();

        // Проверяем, что сервер ответил статус-кодом 201
        BasicApiAssert.assertThat(response)
                .statusCodeIsEqual(200);

        // Получаем список всех товаров и выводим его в консоль в красивом формате.
        // Метод prettyPrint() из REST Assured выводит JSON с отступами.
        GoodsApiExample.getList().prettyPrint();
    }
}




