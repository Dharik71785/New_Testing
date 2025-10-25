package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base;

public class Login_Locators extends Base{
	public static WebElement getUserName()
	{
		return driver.findElement(By.id("username"));
	}
	public static WebElement getPassword()
	{
		return driver.findElement(By.id("password"));
	}
	public static WebElement getLogin()
	{
		return driver.findElement(By.id("login"));
	}

}
