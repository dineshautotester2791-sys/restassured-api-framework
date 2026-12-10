package com.api.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("STARTING TEST: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASSED TEST: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAILED TEST: {} - Reason: {}", result.getName(), result.getThrowable().getMessage());
    }
}