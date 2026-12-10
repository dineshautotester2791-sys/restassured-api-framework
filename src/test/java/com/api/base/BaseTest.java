package com.api.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void globalSetup() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}