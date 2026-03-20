package com.hcltech.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.hcltech.utils.WaitUtils;
public class BasePage {
	public static WebDriver driver;
	protected WaitUtils wait;
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WaitUtils(driver);  
		PageFactory.initElements(driver, this);
		wait = new WaitUtils(driver);
	}
}