package com.michel.framework.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.michel.framework.pages.BasePage;
import com.michel.framework.pages.LoginPage;
import com.michel.framework.utils.ConfigReader;

public class LoginErrorTest extends BaseTest {

	LoginPage login;
	
	@Test
	public void loginTestCredencialesErroneas() {
		
		
		driver.get(ConfigReader.getProperty("url"));

	    login = new LoginPage(driver);
	    

	    login.hacerLogin("standard_user", "pass_incorrecto");
	    
	    
	    String mensajeError = login.obtenerMensajeErrorLogin();
	    
	    
	    Assert.assertEquals(mensajeError, "Epic sadface: Username and password do not match any user in this service");
	}

	
	
}
