package assertion;

import io.restassured.response.Response;
import org.assertj.core.api.AbstractAssert;

// Создаем новый класс ассертов для сущности "Goods" (Товары).
public class GoodsApiAssert extends AbstractAssert<GoodsApiAssert, Response> {

    // Конструктор, который принимает ответ API.
    public GoodsApiAssert(Response actual) {
        // Передаем сам ответ и класс текущего ассерта в родительский конструктор.
        super(actual, GoodsApiAssert.class);
    }

    // Метод для проверки сценария, когда список товаров пуст.
    public GoodsApiAssert emptyListIsOk() {

        // ВНИМАНИЕ: Здесь вызывается статический метод из другого вашего класса (BasicApiAssert).
        // Мы передаем в него текущий ответ (actual), тем самым применяя базовые проверки.
        BasicApiAssert.assertThat(actual)
                .statusCodeIsEqual(200)             // Проверяем, что статус 200 (OK)
                .bodyFieldExists("data")            // Проверяем, что в JSON есть поле "data"
                .listIsEmpty("data.result");        // Проверяем, что массив "data.result" пуст

        // Возвращаем this, чтобы можно было продолжить цепочку (если понадобится).
        return this;
    }
}
