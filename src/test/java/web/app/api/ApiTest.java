package web.app.api;

import static io.restassured.RestAssured.given;
import java.util.HashMap;
import org.hamcrest.CoreMatchers;
import static org.hamcrest.CoreMatchers.equalTo;
import org.junit.jupiter.api.Test;

public class ApiTest {

  private static final String URL = "http://localhost:8888/students";

  @Test
  void getStudentsTest() {
    given()
    .when()
        .get(URL)
    .then()
        .log()
        .body();
  }

  @Test
  void getStudentByIdWithURL() {
    int id = 1;
    String endpoint = URL + "?id=" + id;
    given()
    .when()
        .get(endpoint)
    .then()
        .assertThat().body("id", equalTo(id))
        .log().body();
  }

  @Test
  void getStudentByIdUsingURL() {
    int id = 1;
    String endpoint = URL + "?id=" + id;
    given()
    .when()
        .get(endpoint)
    .then()
        .assertThat().body("id", equalTo(id))
        .log().body();
  }

  @Test
  void getStudentByIdUsingQueryParam() {
    int id = 2;
    given()
        .queryParam("id", id)
    .when()
        .get(URL)
    .then()
        .assertThat().body("id", equalTo(id))
        .statusCode(200)
        .log().body();
  }

  @Test
  void postStudentTest() {
    String json = """
        {
        \"firstName\": \"Jack\",
        \"lastName\": \"Daniel\",
        \"email\": \"jack_daniel@anywhere.school\"
        }
        """;
    given()
        .header("Content-Type", "application/json")
        .body(json)
    .when()
        .post(URL)
    .then()
        .statusCode(200)
        .log().body();
  }

  @Test
  void postStudentWithSingleFieldTest() {
    String json = """
        {
        \"firstName\": \"Sm`ith\"
        }
        """;
    given()
        .header("Content-Type", "application/json")
        .body(json)
    .when()
        .post(URL)
    .then()
        .statusCode(200)
        .log().body();
  }

  @Test
  void postStudentUsingJsonObjectTest() {
    StudentDto dto = new StudentDto("Aamir", "Khan",
        "aamir_khan@anywhere.school");
    given()
        .header("Content-Type", "application/json")
        .body(dto)
    .when()
        .post(URL)
    .then()
        .statusCode(200)
        .log().body();
  }

  @Test
  void updateStudentTest() {
    int id = 1;
    StudentDto dto = new StudentDto("Emmanuel", "Garcia",
        "emmanuel_ garcia@anywhere.school");
    String endpoint = URL + "/" + id;

    given()
        .header("Content-Type", "application/json")
        .body(dto)
      .when()
        .put(endpoint)
      .then()
        .statusCode(200)
        .log().body();
  }

  @Test
  void updateStudentNameTest() {
    int id = 1;
    StudentDto dto = new StudentDto("Shanti", null,
        null);
    String endpoint = URL + "/{id}";

    given()
        .header("Content-Type", "application/json")
        .body(dto)
    .when()
        .put(endpoint, id)
    .then()
        .statusCode(200)
        .log().body();
  }

  @Test
  void deleteStudentTest() {
    int id = 2;
    String endpoint = URL + "/{id}";

    given()
    .when()
        .delete(endpoint, id)
    .then()
        .log().body()
        .assertThat()
          .statusCode(200)
          .assertThat().body("id", equalTo(id));
  }

  @Test
  void deleteStudentTest1() {
    String endpoint = URL + "/{id}";
    int id = 2;

    given()
    .when()
        .pathParams("id", 4)
        .delete(endpoint)
    .then()
        .log().body()
        .assertThat()
          .statusCode(200);
  }
}