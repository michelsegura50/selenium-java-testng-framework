package com.michel.framework.test;
import org.testng.annotations.Test;

import com.michel.framework.pages.LoginPage;
import com.michel.framework.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.DataProvider;

public class LoginDataProviderTest extends BaseTest{
	
	LoginPage login;
	
	@DataProvider(name = "credenciales")
	
	public Object[][] obtenerCredenciales() 
	{	
		return new Object[][]
		{ 
			{"standard_user", "secret_sauce", true, ""},
			{"standard_user", "incorrecta", false, "Epic sadface: Username and password do not match any user in this service"},
			{"usuario_inexistente", "secret_sauce", false, "Epic sadface: Username and password do not match any user in this service"},
			{"", "", false, "Epic sadface: Username is required"},
			{"standard_user", "", false, "Epic sadface: Password is required"}
		};
	}
	
	@Test(dataProvider = "credenciales")
	public void probarCredenciales(String usuario, String password, boolean resultadoLogin, String mensajeEsperado) 
	{
		
		driver.get(ConfigReader.getProperty("url"));

	    login = new LoginPage(driver);
	    
	    login.hacerLogin(usuario, password);
	    
	    if (resultadoLogin) {
	        // Login exitoso
	    	Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
	    } else {
	        // Login fallido
	    	Assert.assertEquals(login.obtenerMensajeErrorLogin(), mensajeEsperado);
	    	
	    }
	}
	

}
