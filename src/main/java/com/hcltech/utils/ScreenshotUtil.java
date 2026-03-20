package com.hcltech.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriverException;

public class ScreenshotUtil {
	private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);

	public static String captureScreenshot(WebDriver driver, String testName) {
		if (driver == null) {
			logger.error("Driver is null. Screenshot not captured.");
			return "";
		}
		try {
			if (driver.getWindowHandles().isEmpty()) {
				logger.warn("No active window. Screenshot skipped.");
				return "";
			}
		} catch (WebDriverException e) {
			logger.error("Browser already closed. Screenshot skipped.");
			return "";
		}
		String fileName = testName + ".png";
		String folderPath = System.getProperty("user.dir") + "/screenshots/";
		File folder = new File(folderPath);
		if (!folder.exists()) {
			folder.mkdirs();
			logger.info("Screenshot folder created: " + folderPath);
		}
		String filePath = folderPath + fileName;
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File(filePath);
			FileUtils.copyFile(src, dest);
			logger.info("Screenshot saved: " + filePath);
		} catch (NoSuchWindowException e) {
			logger.error("Window already closed. Screenshot not captured.");
		} catch (IOException e) {
			logger.error("IO Exception while saving screenshot", e);
		}
		return filePath;
	}
}