package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.Base;

public class BookHotel_Locators extends SelectHotel_Locators{
	public static WebElement getFirst()
	{
		return driver.findElement(By.id("first_name"));
	}
	public static WebElement getLast()
	{
		return driver.findElement(By.id("last_name"));
	}
	public static WebElement getAddress()
	{
		return driver.findElement(By.id("address"));
	}
	public static WebElement getCreditNumber()
	{
		return driver.findElement(By.id("cc_num"));
	}
	public static WebElement getCardType()
	{
		return driver.findElement(By.id("cc_type"));
	}
	public static WebElement getMonth()
	{
		return driver.findElement(By.id("cc_exp_month"));
	}
	public static WebElement getYear()
	{
		return driver.findElement(By.id("cc_exp_year"));
	}
	public static WebElement getCVV()
	{
		return driver.findElement(By.id("cc_cvv"));
	}
	public static WebElement getBook()
	{
		return driver.findElement(By.id("book_now"));
	}
	public static void getOrderID()
	{
		WebElement id= driver.findElement(By.id("order_no"));
		String result=id.getAttribute("value");
		System.out.println("Order ID is..."+result);
			
	}

}
