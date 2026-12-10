package com.api.specs;

import com.api.config.ConfigManager;
import com.api.utils.AuthManager;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.get("base.uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + AuthManager.getToken())
                .addFilter(new AllureRestAssured()) // Attaches request/response to Allure
                .log(LogDetail.ALL)
                .build();
    }

    public static ResponseSpecification getResponseSpec() {
        long maxTimeout = Long.parseLong(ConfigManager.get("timeout"));
        return new ResponseSpecBuilder()
                .expectResponseTime(lessThan(maxTimeout))
                .log(LogDetail.ALL)
                .build();
    }
}