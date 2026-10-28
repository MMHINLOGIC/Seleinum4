package cap.utilities;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiTesting {

    private static final String BASE_URI = "https://portalapiv2.managemyhealth.co.nz";

    // SignIn API
//    public static Response signIn(String body) {
//        return RestAssured.given()
//                .baseUri(BASE_URI)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .when()
//                .post("/api/Account/SignInV2")
//                .then()
//                .extract().response();
//    }

    public static String getBearerToken(String body) {
        Response loginResponse = VerificationCode(body);
        if (loginResponse.getStatusCode() == 200) {
            String token = loginResponse.jsonPath().getString("access_token");
            if (token == null || token.isEmpty()) {
                throw new RuntimeException("Login succeeded but token is empty: "
                        + loginResponse.getBody().asString());
            }
            return token;
        } else {
            throw new RuntimeException("Login failed: " + loginResponse.getBody().asString());
        }
    }

    public static Response getRequest(String endpoint) {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .get(endpoint)
                .then()
                .extract().response();
    }

    public static Response SignIn(String body) {
        return given().baseUri("https://portalapiv2.managemyhealth.co.nz")
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/Account/SignInV2")
                .then()
                .extract().response();
    }


    public static Response VerificationCode(String body) {
        return given().baseUri("https://portalapiv2.managemyhealth.co.nz")
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/Account/VerificationCode")
                .then()
                .extract().response();
    }

    public static Response getPatientDashboardServices(String token) {
        return RestAssured.given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/Account/GetPatientDashboardServices")
                .then()
                .extract().response();
    }




}
