package assertion;

import io.restassured.response.Response;
import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.Assertions;

import java.util.Collections;

// Создаем свой класс для проверок, наследуясь от AbstractAssert.
// BasicApiAssert - это тип нашего класса (нужен для цепочек вызовов).
// Response - это тип объекта, который мы будем проверять (ответ API).
public class BasicApiAssert extends AbstractAssert<BasicApiAssert, Response> {

    // Конструктор принимает ответ API, который мы хотим проверить.
    public BasicApiAssert(Response actual) {
        // Вызываем конструктор родителя (AbstractAssert).
        // Передаем сам объект (actual) и класс нашего ассерта (нужен для правильного вывода ошибок).
        super(actual, BasicApiAssert.class);
    }

    // Статический метод для удобного старта проверки (как assertThat в AssertJ).
    public static BasicApiAssert assertThat(Response actual) {
        return new BasicApiAssert(actual);
    }

    // Метод для проверки статус-кода ответа
    public BasicApiAssert statusCodeIsEqual(int code) {

        // Используем стандартный assertThat из AssertJ, чтобы проверить статус-код.
        // Actual.statusCode() — получает фактический код из ответа (например, 200).
        Assertions.assertThat(actual.statusCode())

                // Добавляем описание (сообщение), которое появится, если тест упадет.
                // .formatted(code) подставляет ожидаемый код в строку.
                // Результат: "Status code must be equals to 200"
                .as("Status code must be equals to %d".formatted(code))

                // Сама проверка: фактический код должен быть равен ожидаемому (code).
                .isEqualTo(code);

        // Возвращаем текущий объект, чтобы можно было вызвать следующий метод проверки
        return this;
    }

    // Проверка наличия поля в теле ответа
    // Метод для проверки, что в теле ответа (JSON) существует определенное поле.
    // Path — это путь к полю (например, "data.id" или "user.name").
    public BasicApiAssert bodyFieldExists(String path) {

        // actual.jsonPath().getString(path) — извлекает значение поля по указанному пути.
        Assertions.assertThat(actual.jsonPath().getString(path))

                // Проверяем, что извлеченное значение НЕ РАВНО null.
                .isNotNull();

        // Возвращаем this для продолжения цепочки проверок
        return this;
    }

    // Проверяет, что поле по пути path равно value (без учета регистра)
    public BasicApiAssert bodyFieldEquals(String path, String value) {

        // Достаем значение из JSON и передаем в AssertJ
        Assertions.assertThat(actual.jsonPath().getString(path))

                // Сообщение при ошибке (используем String.format для совместимости)
                .as(String.format("Field by path %s must be equals '%s'", path, value))

                // Сравниваем значения, игнорируя регистр букв
                .isEqualToIgnoringCase(value);

        // Возвращаем this для цепочки вызовов
        return this;
    }

    // Метод проверяет, что массив (список) по указанному пути (path) в JSON-ответе пуст.
    public BasicApiAssert listIsEmpty(String path) {

        // actual.jsonPath().getList(path) — извлекает массив из JSON по указанному пути.
        // Например, если path = "data.users", он достанет список пользователей.
        Assertions.assertThat(actual.jsonPath().getList(path))

                // Проверяем, что полученный список не содержит ни одного элемента.
                // Метод .isEmpty() из AssertJ проверяет, что размер коллекции равен 0.
                .isEmpty();

        // Возвращаем this для продолжения цепочки проверок.
        return this;
    }

    // Проверка наличия либо содержимого заголовка (Header)
    // Метод проверяет, что заголовок с именем headerName равен ожидаемому значению expectedValue
    public BasicApiAssert headerIsEqual(String headerName, String expectedValue) {

        // actual.header(headerName) — извлекает значение указанного заголовка из ответа.
        Assertions.assertThat(actual.header(headerName))
                // Добавляем понятное описание для вывода при ошибке
                .as("Значение заголовка '%s' не совпадает", headerName)
                // Проверяем точное совпадение
                .isEqualTo(expectedValue);

        return this;
    }

    // Проверка значения поля в теле ответа (Body Field)
    // Метод проверяет, что поле по указанному пути (path) имеет ожидаемое значение (expectedValue)
    public BasicApiAssert bodyFieldIsEqual(String path, Object expectedValue) {

        // actual.jsonPath().get(path) — извлекает значение поля.
        // Используем Object, так как поле может быть числом, строкой, булевым и т.д.
        Assertions.assertThat(Collections.singletonList(actual.jsonPath().get(path)))
                .as("Значение поля '%s' не совпадает", path)
                .isEqualTo(expectedValue);

        return this;
    }

    // Проверка размера массива/списка (List Size)
    // Метод проверяет, что массив по указанному пути (path) имеет ожидаемый размер (expectedSize)
    public BasicApiAssert listSizeIsEqual(String path, int expectedSize) {

        // actual.jsonPath().getList(path) — извлекает массив по пути.
        // AssertJ может напрямую проверять размер коллекции методом .hasSize()
        Assertions.assertThat(actual.jsonPath().getList(path))
                .as("Размер массива '%s' не равен %d", path, expectedSize)
                .hasSize(expectedSize);

        return this;
    }

    // Проверка наличия элемента в массиве (List Contains)
    // Метод проверяет, что массив по пути (path) содержит определенный элемент (expectedItem)
    public BasicApiAssert listContains(String path, Object expectedItem) {

        // Извлекаем массив в виде списка
        Assertions.assertThat(actual.jsonPath().getList(path))
                .as("Массив '%s' не содержит элемент '%s'", path, expectedItem)
                // Проверяем, что элемент есть в коллекции
                .contains(expectedItem);

        return this;
    }
}
