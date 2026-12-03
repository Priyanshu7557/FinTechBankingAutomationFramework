package com.priyanshu.qa.api;
import com.priyanshu.qa.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class PostApiTests {
    @BeforeClass
    public void configure() { RestAssured.baseURI = ConfigReader.get("api.base.url"); }

    @Test
    public void getPostShouldReturnExpectedData() {
        given().pathParam("id", 1).when().get("/posts/{id}").then()
            .statusCode(200).contentType(ContentType.JSON)
            .body("id", equalTo(1)).body("title", notNullValue()).body("userId", equalTo(1));
    }

    @Test
    public void createPostShouldReturnSubmittedValues() {
        String body = "{\"title\":\"FinTech automation test\",\"body\":\"Sample payload\",\"userId\":1}";
        given().contentType(ContentType.JSON).body(body).when().post("/posts").then()
            .statusCode(201).body("id", notNullValue())
            .body("title", equalTo("FinTech automation test")).body("userId", equalTo(1));
    }

    @Test
    public void updatePostShouldReturnUpdatedValues() {
        String body = "{\"id\":1,\"title\":\"Updated FinTech test\",\"body\":\"Updated sample\",\"userId\":1}";
        given().contentType(ContentType.JSON).body(body).pathParam("id", 1).when().put("/posts/{id}").then()
            .statusCode(200).body("id", equalTo(1)).body("title", equalTo("Updated FinTech test"));
    }

    @Test
    public void deletePostShouldReturnSuccessStatus() {
        given().pathParam("id", 1).when().delete("/posts/{id}").then().statusCode(200);
    }
}
