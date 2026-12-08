package com.michel.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage{

	public InventoryPage(WebDriver driver) {
		super(driver);
		
	}
	
	By tituloProductos = By.className("title");
	
	public boolean paginaInventarioVisible() 
	{
		return esVisible(tituloProductos);
	}
	
	public String obtenerTitulo() 
	{
		return obtenerTexto(tituloProductos);
	}
}
