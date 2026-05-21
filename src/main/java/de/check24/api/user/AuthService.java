package de.check24.api.user;

import io.restassured.response.Response;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class AuthService {
    private Map<String, String> headers;
    private Map<String, String> cookies;
    private String body;
    private Response response;

    public void setHeaders(Map<String, String> headers) { this.headers = headers; }
    public void setCookies(Map<String, String> cookies) { this.cookies = cookies; }
    public void setBody(String body) { this.body = body; }

    public void doPostRequest(String url) {
        var request = given()
                .headers(headers)
                .log().all()
                .contentType("application/json");

        if (cookies != null) {
            request.cookies(cookies);
        }

        response = request.body(body).when().post(url);
    }

    public int getStatusCode() { return response.getStatusCode(); }

    public String getBody() { return response.getBody().asPrettyString(); }

    public Map<String, String> getCookies() { return response.getCookies(); }

    public String getCsrfToken() {
        return response.jsonPath().getString("csrf_token");
    }

    public void doRequest() {
        doPostRequest("https://accounts.check24.com/login/api/user/existsextended/");
    }

    public String getMessage() {
        return response.jsonPath().getString("message");
    }
}
