package com.michel.framework.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	public static WebDriver getDriver(String browser) 
	{
		
			if(browser == null)
			{
				throw new IllegalArgumentException
				(
						"El navegador no puede ser null"
				);
			} 
			else if(browser.equalsIgnoreCase("Firefox"))
			{
				return new FirefoxDriver();
			} 
			else if(browser.equalsIgnoreCase("Edge")) 
			{
				return new EdgeDriver();
			} 
			
			else if(browser.equalsIgnoreCase("Chrome")) 
			{
				return new ChromeDriver();
			} 
		
			else 
			{
				throw new IllegalArgumentException
				(
						"Navegador no soportado: " + browser
				);
			}
		
		}
	
}
