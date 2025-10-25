package com.execution;

import org.openqa.selenium.WebElement;

import com.base.Base;
import com.locators.BookHotel_Locators;

public class Login_Execution extends BookHotel_Locators{
	public static void browser()
	{
		Base.launchBrowser("Chrome");
	}
	public static void url()
	{
		Base.loadURL(read_props("URL"));
	}
	public static void maximize()
	{
		Base.maximize();
	}
	public static void username()
	{
		Base.Input(getUserName(),read_props("username"));
	}
	public static void password()
	{
		Base.Input(getPassword(), read_props("password"));
	}
	public static void login()
	{
		Base.clickElement(getLogin());
	}

}
