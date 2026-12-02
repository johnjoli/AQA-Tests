package api;

import static io.restassured.RestAssured.given;

public class AuthApiClient {

    private final String BASE_URI = "https://reqres.in/api";

    public String loginAndGetToken(String email, String password) {

        String requestBody = "{\"email\": \"" + email + "\", \"password\": \"" + password + "\"}";

        return given()
                .baseUri(BASE_URI)
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}
