package com.execution;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.Base;

public class BookHotel_Execution extends SelectHotel_Execution{
	public static void First()
	{
		Base.Input(getFirst(), getCellType("HotelData", 8, 0));
	}
	public static void Last()
	{
		Base.Input(getLast(), getCellType("HotelData", 9, 0));
	}
	public static void Address()
	{
		Base.Input(getAddress(), getCellType("HotelData", 10, 0));
	}
	public static void CreditCard()
	{
		Base.Input(getCreditNumber(), getCellType("HotelData", 11, 0));
	}
	public static void CardType()
	{
		Base.dropVisibleText(getCardType(), getCellType("HotelData", 12, 0));
	}
	public static void Month()
	{
		Base.dropVisibleText(getMonth(), getCellType("HotelData", 13, 0));
	}
	public static void Year()
	{
		Base.dropVisibleText(getYear(), getCellType("HotelData", 14, 0));
	}
	public static void CVV()
	{
		Base.Input(getCVV(), getCellType("HotelData", 15, 0));
		
	}
	public static void Book()
	{
		Base.clickElement(getBook());
	}
	public static void OrderID()
	{
		Base.WaitTillInvisible("cc_cvv");
		getOrderID();
	}
}
