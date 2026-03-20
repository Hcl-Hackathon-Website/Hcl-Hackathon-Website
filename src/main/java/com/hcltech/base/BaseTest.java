package com.hcltech.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import com.hcltech.config.ConfigReader;
import com.hcltech.utils.CleanupUtils;
import com.hcltech.utils.FolderUtils;
@Listeners(com.hcltech.reports.ExtentManager.class)
public class BaseTest {
	protected WebDriver driver;
	@BeforeSuite
	public void setup() throws Exception {
		CleanupUtils.cleanProjectFolders();
		FolderUtils.createFolder("screenshots");
		FolderUtils.createFolder("reports");
		FolderUtils.createFolder("logs");
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		DriverFactory.getDriver().get(ConfigReader.get("url"));
	}

	@AfterSuite
	public void tearDown() throws Exception {
		DriverFactory.quitDriver();
	}
}