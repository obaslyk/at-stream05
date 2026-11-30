package endpoints;

import io.restassured.specification.RequestSpecification;
import java.util.Map;
import static io.restassured.RestAssured.given;


public class RestApiBuilder {

    RequestSpecification rs;

    public RestApiBuilder() {
        // Инициализируем объект RequestSpecification.
        // Метод given() из REST Assured создает базовую "заготовку" для будущего HTTP-запроса.
        rs = given().log().all();
    }

    // Статический метод, который служит "точкой входа" для создания билдера.
    // Позволяет писать код в стиле: RestApiBuilder.getBuilder().setUrl(...)
    public static RestApiBuilder getBuilder() {
        return new RestApiBuilder();
    }

    // Перегруженный статический метод. Удобен, если вы сразу знаете URL.
    // Создает билдер и тут же вызывает у него метод setUrl.
    public static RestApiBuilder getBuilder(String url) {
        return new RestApiBuilder().setUrl(url);
    }

    // Авторизация
    public RestApiBuilder addAuth(String login, String password) {
        rs = rs.auth().basic(login, password);
        return this;
    }

    // Метод для добавления Cookie в HTTP-запрос.
    // Возвращает текущий объект (this), чтобы можно было продолжать цепочку вызовов.
    public RestApiBuilder addCookie(String name, String value) {
        // Метод cookie() принимает имя куки и её значение и добавляет их в заголовки запроса.
        rs = rs.cookies(Map.of(name, value));

        // Возвращаем this для поддержки Fluent API (цепочек вызовов)
        return this;
    }

    // Метод для установки базового адреса (URL) запроса.
    public RestApiBuilder setUrl(String url) {
        // rs.baseUri(url) добавляет указанный url к нашей спецификации запроса.
        // Так как методы REST Assured возвращают измененный объект, мы сохраняем его обратно в rs.
        rs = rs.baseUri(url);

        // Возвращаем this (текущий объект билдера).
        // Это главная фишка паттерна Builder: позволяет выстраивать цепочки вызовов
        // (например: .setUrl("...").addAuth("...").addHeader("..."))
        return this;
    }

    // Добавление заголовка (Header)
    public RestApiBuilder addHeader(String key, String value) {
        rs = rs.header(key, value);
        return this;
    }

    // Добавление Query-параметра (например: ?search=test)
    public RestApiBuilder addQueryParam(String key, String value) {
        rs = rs.queryParam(key, value);
        return this;
    }

    // Добавление Path-параметра (например: /users/{id})
    public RestApiBuilder addPathParam(String key, Object value) {
        rs = rs.pathParam(key, value);
        return this;
    }

    // Установка тела запроса (в виде строки, обычно JSON)
    public RestApiBuilder setBody(String body) {
        rs = rs.body(body);
        return this;
    }

    // Добавление Content-Type
    public RestApiBuilder setContentType(io.restassured.http.ContentType type) {
        rs = rs.contentType(type);
        return this;
    }

    // Метод для установки базового пути (Base Path) для всех запросов.
    // Например, если baseUri = "https://api.com", а basePath = "/v1",
    // то итоговый адрес запроса будет "https://api.com/v1".
    public RestApiBuilder setBasePath(String path) {

        // Добавляем базовый путь к нашей спецификации запроса (RequestSpecification).
        rs = rs.basePath(path);

        // Возвращаем текущий объект (this), чтобы можно было продолжить
        // выстраивать цепочку вызовов (Fluent API).
        return this;
    }

    // Метод для получения готового объекта RequestSpecification.
    // Его вызывают в самом конце цепочки (после setUrl, addAuth, addHeader и т.д.),
    // чтобы передать эти настройки в сам HTTP-запрос (например, в методы get(), post() и т.д.).
    public RequestSpecification getRS() {
        // Возвращаем настроенный объект rs, который мы "собирали" во всех предыдущих методах билдера
        return rs;
    }

    // Статический метод, который возвращает готовый объект RequestSpecification.
    // Скорее всего, используется в тестах как быстрый способ получить настроенный запрос.
    public static RequestSpecification getBaseRS() {
        // 1. Задаем базовый адрес сервера (например, локальный сервер для тестов)
        String url = "http://localhost:8080";
        // 2. Задаем базовый путь API (добавится к URL при отправке запроса)
        String path = "/goods";
        // 3. Логин для базовой авторизации
        String login = "admin";
        // 4. Пароль для базовой авторизации
        String password = "secret123";
        // 5. Собираем запрос, используя наш паттерн "Строитель" (Builder):
        return getBuilder(url)                 // Создаем билдер и устанавливаем URL
                .setBasePath(path)             // Добавляем путь /api
                .addAuth(login, password)      // Добавляем Basic Auth (логин и пароль)
                .getRS();                      // Возвращаем готовый RequestSpecification
    }

}
