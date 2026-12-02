package api;


import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private final String BASE_URI = "https://reqres.in/api";

    public ValidatableResponse getUser(int userId, String token) {

        return given()
                .baseUri(BASE_URI)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .get("/users/" + userId)
                .then()
                .statusCode(401);

    }
}
