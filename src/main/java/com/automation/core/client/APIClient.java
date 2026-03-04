package com.automation.core.client;

import com.automation.config.ConfigFactory;
import com.automation.reports.ExtentLogger;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class APIClient {

    private static String bearerToken = null;
    private static String basicAuthUsername = null;
    private static String basicAuthPassword = null;

    private APIClient() {
    }

    private static RequestSpecification getRequestSpec() {
        RequestSpecification spec = RestAssured.given()
                .baseUri(ConfigFactory.getConfig().base_url())
                .contentType(ContentType.JSON);

        if (bearerToken != null) {
            spec.header("Authorization", "Bearer " + bearerToken);
        } else if (basicAuthUsername != null && basicAuthPassword != null) {
            spec.auth().basic(basicAuthUsername, basicAuthPassword);
        }
        return spec;
    }

    public static void setBearerToken(String token) {
        bearerToken = token;
        basicAuthUsername = null;
        basicAuthPassword = null;
    }

    public static void setBasicAuth(String username, String password) {
        basicAuthUsername = username;
        basicAuthPassword = password;
        bearerToken = null;
    }

    public static void clearAuth() {
        bearerToken = null;
        basicAuthUsername = null;
        basicAuthPassword = null;
    }

    public static Response get(String endpoint) {
        Response response = getRequestSpec().get(endpoint);
        logReporting(response);
        return response;
    }

    public static Response get(String endpoint, Map<String, Object> queryParams) {
        Response response = getRequestSpec().queryParams(queryParams).get(endpoint);
        logReporting(response);
        return response;
    }

    public static Response post(String endpoint, Object body) {
        Response response = getRequestSpec().body(body).post(endpoint);
        logReporting(response);
        return response;
    }

    public static Response put(String endpoint, Object body) {
        Response response = getRequestSpec().body(body).put(endpoint);
        logReporting(response);
        return response;
    }

    public static Response delete(String endpoint) {
        Response response = getRequestSpec().delete(endpoint);
        logReporting(response);
        return response;
    }

    private static void logReporting(Response response) {
        ExtentLogger.logInfo("Status Code: " + response.getStatusCode());
        ExtentLogger.logInfo("Response Time: " + response.getTime() + "ms");
    }
}
