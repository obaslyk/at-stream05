package smoke;

import assertion.BasicApiAssert;
import endpoints.GoodsApiExample;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Random;

    @DisplayName("/goods/add")
    public class CreateGoodTests {

        String goodName = "Macbook 'Кабачок' " + new Random().nextInt(1000, 9999);
        Double price = new Random().nextDouble(0, 20);
        Integer id;

        @Test
        @DisplayName("200")
        void createGood() {
            Response response = GoodsApiExample.addGood(goodName, price);
            id = response.jsonPath().getInt("data.id");
            BasicApiAssert.assertThat(response)
                    .statusCodeIsEqual(200)
                    .bodyFieldExists("message")
                    .bodyFieldEquals("message", "success");
        }

        @Test
        @DisplayName("400")
        void createGoodWithEmptyName() {
            Response response = GoodsApiExample.addGood("", price);
            BasicApiAssert.assertThat(response)
                    .statusCodeIsEqual(400);
        }

        @AfterEach
            // Запускается автоматически после каждого теста
        void deleteTestData() {
            if (id != null) { // Проверяем, что ID был получен (тест не упал раньше)
                GoodsApiExample.deleteGood(id); // Удаляем созданный товар с сервера
            }
        }
    }

