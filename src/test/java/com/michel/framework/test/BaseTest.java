package com.michel.framework.test;

import com.michel.framework.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.michel.framework.factory.DriverFactory;

public class BaseTest {

	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp() 
	{
		driver = DriverFactory.getDriver(
				ConfigReader.getProperty("browser")
				);
	}
	
	@AfterMethod
	public void tearDown() 
	{
		driver.quit();
	}
}
