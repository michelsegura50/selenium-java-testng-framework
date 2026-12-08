package com.michel.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage extends BasePage{

	//Atributos
	By userName = By.id("user-name");
	By userPassword = By.id("password");
	By buttonLogin = By.id("login-button");
	By errorMessage = By.cssSelector(".error-message-container.error");
	//By linkForgotPassowrd = By.id("linkForgotPassowrd");
	
	
	
	//Constructor
	public LoginPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	
	public void hacerLogin(String usuario, String password) 
	{

	    // escribir usuario
		escribir(userName, usuario);
	    // escribir password
		escribir(userPassword,password);
	    // click login
		click(buttonLogin);
	}
	
	public String obtenerMensajeErrorLogin()
	{
		return obtenerTexto(errorMessage);
	}
	

}
