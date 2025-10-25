package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SelectHotel_Locators extends SearchHotel_Locators{
	public static WebElement getButton()
	{
		return driver.findElement(By.id("radiobutton_0"));
	}
	public static WebElement getcontinue()
	{
		return driver.findElement(By.id("continue"));
	}
	
}
