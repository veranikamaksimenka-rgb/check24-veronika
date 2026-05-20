package de.check24.tests.api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiTest {

    private final String SHARED_TOKEN = "a768aac6a20ba9ceeeba29577d441159e62eb35bada921e8fde685b742d79b6e.Om_nYCbJaQKe8_FhvwKY458A_5CNZxCMHOIboJalsc";

    @Test
    public void test01_checkUserExists() {
        given()
                .baseUri("https://accounts.check24.com")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/110.0.0.0 Safari/537.36")
                .contentType(ContentType.JSON)
                .body("{\"a\":\"test@test.com\",\"product\":\"check24_sso\",\"csrf_token\":\"" + SHARED_TOKEN + "\"}")
                .when()
                .post("/login/api/user/existsextended/")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void test02_checkEmailAndProcessContinue() {
        String myFreshToken = "35660445827e947f9b55c3919919be9d403fa9d1a68efbf208198be25514cf92.v3d2DtnZPPpLmgekQX7CwVx3-Pc2mRZ2WWQz9Injw6M";

        var response = given()
                .baseUri("https://accounts.check24.com")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0 Safari/537.36")
                .contentType(ContentType.JSON)
                .body("{\"a\":\"test@test.com\",\"product\":\"check24_sso\",\"csrf_token\":\"" + myFreshToken + "\"}")
                .when()
                .post("/login/api/user/existsextended/")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract().response();

        Map<String, String> cookies = response.getCookies();

        given()
                .baseUri("https://accounts.check24.com")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0 Safari/537.36")
                .cookies(cookies)
                .contentType(ContentType.JSON)
                .body("{" +
                        "\"uli_context\":\"kb\"," +
                        "\"csrf_token\":\"" + myFreshToken + "\"," +
                        "\"deviceoutput\":\"desktop\"," +
                        "\"auth_api_group\":\"b\"," +
                        "\"entrypoint\":\"email\"," +
                        "\"account_exists\":true" +
                        "}")
                .when()
                .post("/login/api/user/authprocesscontinue/")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void test03_threeRequestsChain() {
        String token = "5c04c11b640caa65bb036b7a6f2e1f160d9c9fd23da2365dd42330c779626c61.JWB-5yfPzkBeNq1VcZwD_K0uGG5G9BJfNa5FKhTVGF4";
        String baseUrl = "https://accounts.check24.com";
        String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0 Safari/537.36";

        var resp1 = given()
                .baseUri(baseUrl)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"a\":\"test@test.com\",\"product\":\"check24_sso\",\"csrf_token\":\"" + token + "\"}")
                .post("/login/api/user/existsextended/")
                .then().statusCode(200).extract().response();

        Map<String, String> cookies = resp1.getCookies();

        given()
                .baseUri(baseUrl)
                .cookies(cookies)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"uli_context\":\"kb\",\"csrf_token\":\"" + token + "\",\"deviceoutput\":\"desktop\",\"auth_api_group\":\"b\",\"entrypoint\":\"email\",\"account_exists\":true}")
                .post("/login/api/auth/authprocesscontinue/")
                .then().statusCode(200);

        given()
                .baseUri(baseUrl)
                .cookies(cookies)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"uli_context\":\"kb\",\"csrf_token\":\"" + token + "\",\"deviceoutput\":\"desktop\",\"auth_api_group\":\"b\",\"entrypoint\":\"email\"}")
                // ИСПРАВЛЕНО: с /user/ на /auth/
                .post("/login/api/auth/authprocesscontinue/")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void test04_RequestsChain() {
        String token = "5c04c11b640caa65bb036b7a6f2e1f160d9c9fd23da2365dd42330c779626c61.JWB-5yfPzkBeNq1VcZwD_K0uGG5G9BJfNa5FKhTVGF4";
        String baseUrl = "https://accounts.check24.com";
        String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0 Safari/537.36";

        var resp1 = given()
                .baseUri(baseUrl)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"a\":\"test@test.com\",\"product\":\"check24_sso\",\"csrf_token\":\"" + token + "\"}")
                .post("/login/api/user/existsextended/")
                .then().statusCode(200).extract().response();

        Map<String, String> cookies = resp1.getCookies();

        given()
                .baseUri(baseUrl)
                .cookies(cookies)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"uli_context\":\"kb\",\"csrf_token\":\"" + token + "\",\"deviceoutput\":\"desktop\",\"auth_api_group\":\"b\",\"entrypoint\":\"email\",\"account_exists\":true}")
                .post("/login/api/auth/authprocesscontinue/")
                .then().statusCode(200);

        given()
                .baseUri(baseUrl)
                .cookies(cookies)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{\"uli_context\":\"kb\",\"csrf_token\":\"" + token + "\",\"deviceoutput\":\"desktop\",\"auth_api_group\":\"b\",\"entrypoint\":\"email\"}")
                // ИСПРАВЛЕНО: с /user/ на /auth/
                .post("/login/api/auth/authprocesscontinue/")
                .then()
                .log().all()
                .statusCode(200);

        given()
                .baseUri(baseUrl)
                .cookies(cookies)
                .header("User-Agent", userAgent)
                .contentType(ContentType.JSON)
                .body("{" +
                        "\"uli_context\":\"kb\"," +
                        "\"csrf_token\":\"" + token + "\"," +
                        "\"deviceoutput\":\"desktop\"," +
                        "\"auth_api_group\":\"b\"," +
                        "\"entrypoint\":\"email\"," +
                        "\"remember_me\":true" +
                        "}")
                .when()
                .post("/login/api/auth/authprocesscontinue/")
                .then()
                .log().all()
                .statusCode(200);
    }
}
