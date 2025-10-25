package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchHotel_Locators extends Login_Locators{
	public static WebElement getLocation()
	{
		return driver.findElement(By.id("location"));
	}
	public static WebElement getHotel()
	{
		return driver.findElement(By.id("hotels"));
	}
	public static WebElement getRoomType()
	{
		return driver.findElement(By.id("room_type"));
	}
	public static WebElement getRoomNos()
	{
		return driver.findElement(By.id("room_nos"));
	}
	public static WebElement getCheckinDate()
	{
		return driver.findElement(By.id("datepick_in"));
	}
	public static WebElement getCheckOutDate()
	{
		return driver.findElement(By.id("datepick_out"));
	}
	public static WebElement getAdult()
	{
		return driver.findElement(By.id("adult_room"));
	}
	public static WebElement getchildren()
	{
		return driver.findElement(By.id("child_room"));
	}
	public static WebElement getSubmit()
	{
		return driver.findElement(By.id("Submit"));
	}
	

}
