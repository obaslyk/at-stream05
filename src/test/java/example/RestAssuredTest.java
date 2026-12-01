package example;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

public class RestAssuredTest {

    public record Request1(String foo, Integer foo2) {}

    public record Good (String name, Double price) {}

    private RequestSpecification basicRQ = new RequestSpecBuilder()
            .setBaseUri("http://localhost:8080")
            .log(LogDetail.ALL)
            .addQueryParam("page", 0)
            .build();

    @Test
    void raTest1() {
        given()
                .spec(basicRQ)
                .queryParam("size", 1)
                .auth()
                .basic("admin","secret123")
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    void raTest2() {
        given()
                .spec(basicRQ)
                .queryParam("size", 100)
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200);
    }
}


  /*  @Test
    void raTest() {
        given()
                .baseUri("http://localhost:8080")
                .log().all()
                .queryParam("page", 0)
                .queryParam("size", 1000)
                *//*.contentType(ContentType.JSON)
                .body("""
                        {
                            "foo": "bar",
                            "foo2": 123
                        }
                        """)
                .body(new Request1("bar", 123));*//*
                .when()
                .get("/goods/list")
                .then()
                .log().all()
                .statusCode(200);
    }*/


