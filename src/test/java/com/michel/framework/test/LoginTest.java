package com.michel.framework.test;
import org.testng.Assert;

import org.testng.annotations.Test;

import com.michel.framework.pages.InventoryPage;
import com.michel.framework.pages.LoginPage;
import com.michel.framework.utils.ConfigReader;

public class LoginTest extends BaseTest{

	
	LoginPage login;
	InventoryPage inventory;
	
	@Test
	public void loginTest() {
		
		
		driver.get(ConfigReader.getProperty("url"));

	    login = new LoginPage(driver);
	    inventory = new InventoryPage(driver);
	    

	    login.hacerLogin("standard_user", "secret_sauce");
	    
	    String actualUrl = driver.getCurrentUrl();
	    
	    String esperadaUrl = "https://www.saucedemo.com/inventory.html";
	    
	    Assert.assertEquals(actualUrl, esperadaUrl);
	    Assert.assertTrue(inventory.paginaInventarioVisible());
	    
	    String titulo = inventory.obtenerTitulo();
	    Assert.assertEquals(titulo, "Products");
	}
	
}
