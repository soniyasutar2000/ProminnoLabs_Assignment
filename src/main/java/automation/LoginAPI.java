package automation;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoginAPI {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://backend.passport365ct.shop";

        String requestBody = """
                {
                  "Email":"indigo@yopmail.com",
                  "Password":"Pa$$w0rd!"
                }
                """;

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/api/login");

        System.out.println("Status Code : " + response.getStatusCode());
        System.out.println("Response : ");
        System.out.println(response.getBody().asPrettyString());
    }
}

