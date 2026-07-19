package helpers;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import project.Config;

import static io.restassured.RestAssured.given;

public class DeleteUserHelper {

    @Step("Удаление пользователя")
    public static void deleteUser(String accessToken) {
        RestAssured.baseURI = Config.pageUrl;

        given()
                .header("Content-Type", "application/json")
                .header("Authorization", accessToken)
                .when()
                .delete(Endpoints.USER_ENDPOINT)
                .then()
                .statusCode(202);
        System.out.println("Пользователь удалён. Токен: " + accessToken);
    }
}
