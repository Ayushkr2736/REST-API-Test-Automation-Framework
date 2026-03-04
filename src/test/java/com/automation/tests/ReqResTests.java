package com.automation.tests;

import com.automation.core.base.BaseTest;
import com.automation.core.client.APIClient;
import com.automation.endpoints.Endpoints;
import com.automation.models.User;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ReqResTests extends BaseTest {

    @Test(description = "1. GET list of users")
    public void getListUsersTest() {
        Response response = APIClient.get(Endpoints.USERS);

        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getList("data")).isNotEmpty();
        assertThat(response.getTime()).isLessThan(5000L);
        assertThat(response.getHeader("Content-Type")).contains("application/json");
    }

    @Test(description = "2. POST create user")
    public void postCreateUserTest() {
        User user = User.builder()
                .name("morpheus")
                .job("leader")
                .build();

        Response response = APIClient.post(Endpoints.USERS, user);

        assertThat(response.getStatusCode()).isEqualTo(201);
        assertThat(response.jsonPath().getString("name")).isEqualTo("morpheus");
        assertThat(response.jsonPath().getString("job")).isEqualTo("leader");

        // Schema validation
        response.then().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }

    @Test(description = "3. PUT update user")
    public void putUpdateUserTest() {
        User user = User.builder()
                .name("morpheus")
                .job("zion resident")
                .build();

        Response response = APIClient.put(Endpoints.USERS + "/2", user);

        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("job")).isEqualTo("zion resident");
    }

    @Test(description = "4. DELETE user")
    public void deleteUserTest() {
        Response response = APIClient.delete(Endpoints.USERS + "/2");

        assertThat(response.getStatusCode()).isEqualTo(204);
    }
}
