package com.michel.framework.utils;
import java.util.Properties;
import java.io.InputStream;

public class ConfigReader {

	private static Properties properties = new Properties();
	
	private static void cargarProperties() 
	{
		
		try (InputStream input = ConfigReader.class
				.getClassLoader()
				.getResourceAsStream("config.properties")){
			properties.load(input);
		
		} catch(Exception e) 
			{
				throw new RuntimeException("No se pudo cargar archivo config.properties", e);
			}
	}
		
	
	public static String getProperty(String key) 
	{
		cargarProperties();
		
		return properties.getProperty(key);
		
	}
	
}