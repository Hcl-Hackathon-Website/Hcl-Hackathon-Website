package com.hcltech.listeners;

import java.io.FileNotFoundException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.hcltech.utils.ExcelUtils;
import com.hcltech.utils.ScreenshotUtil;

public class TestListener implements ITestListener {
	private static final Logger logger = LogManager.getLogger(TestListener.class);

	@Override
	public void onStart(ITestContext context) {
		logger.info("Test Execution started..");
	}

	@Override
	public void onTestStart(ITestResult result) {
		logger.info("Test started: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		ExcelUtils.writeTestResult(result.getName(), "PASS");
		logger.info("Test passed: " + result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExcelUtils.writeTestResult(result.getName(), "SKIPPED");
		WebDriver driver = getDriver(result);
		if (driver != null) {
			String path = ScreenshotUtil.captureScreenshot(driver, result.getName() + "_SKIPPED");
			logger.warn("Test skipped: " + result.getName() + " | Screenshot: " + path);
		} else {
			logger.warn("Test skipped: " + result.getName());
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExcelUtils.writeTestResult(result.getName(), "FAIL");
		Throwable exception = result.getThrowable();
		WebDriver driver = getDriver(result);
		if (driver != null) {
			String path = ScreenshotUtil.captureScreenshot(driver, result.getName() + "_FAILED");
			logger.error("Screenshot saved: " + path);
		}
		handleException(exception, result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		logger.info("Test Execution finished..");
	}
	private WebDriver getDriver(ITestResult result) {
		Object testClass = result.getInstance();
		try {
			return (WebDriver) testClass.getClass().getDeclaredField("driver").get(testClass);
		} catch (Exception e) {
			logger.error("Unable to get WebDriver instance", e);
			return null;
		}
	}

	private void handleException(Throwable exception, String testName) {
		if (exception == null) {
			logger.error("Test failed without exception: " + testName);
			return;
		}
		if (exception instanceof TimeoutException) {
			logger.error("TimeoutException in test: " + testName, exception);
		} else if (exception instanceof NoSuchElementException) {
			logger.error("NoSuchElementException in test: " + testName, exception);
		} else if (exception instanceof FileNotFoundException) {
			logger.error("FileNotFoundException in test: " + testName, exception);
		} else if (exception instanceof StaleElementReferenceException) {
			logger.error("StaleElementReferenceException in test: " + testName, exception);
		} else if (exception instanceof ElementNotInteractableException) {
			logger.error("ElementNotInteractableException in test: " + testName, exception);
		} else if (exception instanceof ElementClickInterceptedException) {
			logger.error("ElementClickInterceptedException in test: " + testName, exception);
		} else if (exception instanceof InvalidSelectorException) {
			logger.error("InvalidSelectorException in test: " + testName, exception);
		} else if (exception instanceof JavascriptException) {
			logger.error("JavascriptException in test: " + testName, exception);
		} else if (exception instanceof SessionNotCreatedException) {
			logger.error("SessionNotCreatedException in test: " + testName, exception);
		} else if (exception instanceof WebDriverException) {
			logger.error("WebDriverException in test: " + testName, exception);
		} else if (exception instanceof IllegalArgumentException) {
			logger.error("IllegalArgumentException in test: " + testName, exception);
		} else {
			logger.error("Unknown Exception in test: " + testName, exception);
		}
	}
}