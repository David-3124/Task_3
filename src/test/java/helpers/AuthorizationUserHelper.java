package helpers;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import project.AuthorizationUser;
import project.Config;

import static io.restassured.RestAssured.given;

public class AuthorizationUserHelper {

    @Step("Получение токена доступа")
    public static String getAccessToken(AuthorizationUser authorization) {
        RestAssured.baseURI = Config.pageUrl;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(authorization)
                .when()
                .post(Endpoints.LOGIN_ENDPOINT);

        if (response.statusCode() == 200) {
            return response.path("accessToken");
        }
        return null;
    }
}
