package com.michel.framework.pages;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	//Driver
	protected WebDriver driver;
	
	//Constructor
	public BasePage(WebDriver driver) 
	{
		
		this.driver = driver;
		
	}
	
	public void escribir (By localizador,String texto)
	{
		driver.findElement(localizador).sendKeys(texto);
	}
	
	public void click (By localizador)
	{
		esperarClickeable(localizador);
		
		driver.findElement(localizador).click();
	}
	
	public void esperarClickeable (By localizador)
	{	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until
		(
		ExpectedConditions.elementToBeClickable(localizador)
		);
	}
	
	
	public boolean esVisible(By localizador) 
	{
		try 
		{
			return driver.findElement(localizador).isDisplayed();
		}
		catch(NoSuchElementException e) 
		{
			return  false;
		}
		

	}
	
	public String obtenerTexto(By localizador) 
	{
		esperarElementoVisible(localizador);
		
		
		return driver.findElement(localizador).getText();
	}
	
	public void esperarElementoVisible(By localizador) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until
		(
			ExpectedConditions.visibilityOfElementLocated(localizador)
		);
	}
	
}
