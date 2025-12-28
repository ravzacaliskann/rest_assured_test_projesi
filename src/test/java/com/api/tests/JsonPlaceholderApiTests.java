package com.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


import org.junit.BeforeClass;
import org.junit.Test;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class JsonPlaceholderApiTests {


    private static final long MAX_RESPONSE_TIME_MS = 1500;



    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // -------------------- GET TESTİ --------------------

    @Test
    public void getPostById_shouldReturn200_andExpectedBody_andFastEnough() {
        given()
                .log().all()
                .when()
                .get("/posts/1")             // GET isteği
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue());
    }

    // -------------------- GET TESTİ --------------------

    @Test
    public void getCommentsByPostId_shouldReturn200_andListNotEmpty_andFastEnough() {
        given()
                .log().all()
                .queryParam("postId", 1)
                .when()
                .get("/comments")                // GET isteği
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("size()", greaterThan(0))
                .body("[0].postId", equalTo(1))
                .body("[0].email", notNullValue())
                .body("[0].body", notNullValue());
    }

    // -------------------- POST TESTİ --------------------

    @Test
    public void createPost_shouldReturn201_andEchoRequestFields_andFastEnough() {


        String requestBody = "{ \"title\": \"homework-title\", \"body\": \"homework-body\", \"userId\": 10 }";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/posts")                  // POST isteği gönderilir
                .then()
                .log().all()
                .statusCode(anyOf(is(201), is(200)))
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("title", equalTo("homework-title"))
                .body("body", equalTo("homework-body"))
                .body("userId", equalTo(10))
                .body("id", notNullValue());
    }

    // -------------------- POST TESTİ --------------------


    @Test
    public void createPost_withDifferentData_shouldReturn201_andValidateResponse_andFastEnough() {

        // Farklı test datası
        String requestBody = "{ \"title\": \"second-post\", \"body\": \"this is a second test post\", \"userId\": 5 }";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/posts")                  // POST isteği
                .then()
                .log().all()
                .statusCode(anyOf(is(201), is(200)))
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("title", equalTo("second-post"))
                .body("body", equalTo("this is a second test post"))
                .body("userId", equalTo(5))
                .body("id", notNullValue());
    }

}
