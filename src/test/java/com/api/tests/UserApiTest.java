package com.api.tests;

import com.api.base.BaseTest;
import com.api.constants.Endpoints;
import com.api.models.request.UserRequest;
import com.api.models.response.UserResponse;
import com.api.specs.SpecBuilder;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

@Epic("User Management API")
@Feature("User CRUD Operations")
public class UserApiTest extends BaseTest {

    @Test(priority = 1, description = "Create a new user and verify response payload")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateUser() {
    	UserRequest payload = new UserRequest("Arjun Sharma", "arjun_s", "arjun@example.com");
        UserResponse response = given()
                .spec(SpecBuilder.getRequestSpec())
                .body(payload)
        .when()
                .post(Endpoints.USERS)
        .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(201)
                .extract()
                .as(UserResponse.class);

        Assert.assertNotNull(response.getId(), "User ID should be generated");
        Assert.assertEquals(response.getName(), payload.getName());
        Assert.assertEquals(response.getEmail(), payload.getEmail());
    }

    @Test(priority = 2, description = "Get user by ID and validate JSON schema")
    @Severity(SeverityLevel.BLOCKER)
    public void testGetUserAndSchema() {
        given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 1)
        .when()
                .get(Endpoints.USER_BY_ID)
        .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(200)
                .body("id", equalTo(1))
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }

    @Test(priority = 3, description = "Update an existing user via PUT")
    public void testUpdateUser() {
    	UserRequest updatePayload = new UserRequest("Arjun Updated", "arjun_s", "arjun.new@example.com");
        given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 1)
                .body(updatePayload)
        .when()
                .put(Endpoints.USER_BY_ID)
        .then()
                .spec(SpecBuilder.getResponseSpec())
                .statusCode(200)
                .body("name", equalTo("Arjun Updated"));
    }

    @Test(priority = 4, description = "Verify 404 when fetching non-existent user")
    public void testGetNonExistentUser() {
        given()
                .spec(SpecBuilder.getRequestSpec())
                .pathParam("id", 99999)
        .when()
                .get(Endpoints.USER_BY_ID)
        .then()
                .statusCode(404);
    }
}