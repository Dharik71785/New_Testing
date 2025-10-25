package com.execution;

import com.base.Base;

public class SearchHotel_Execution extends Login_Execution{
	public static void Location()
	{
		Base.dropVisibleText(getLocation(), getCellType("HotelData", 0, 0));
	}
	public static void Hotel()
	{
		Base.dropVisibleText(getHotel(), getCellType("HotelData", 1, 0));
	}
	public static void Room_Type()
	{
		Base.dropVisibleText(getRoomType(), getCellType("HotelData", 2, 0));
	}
	public static void Number_of_Rooms()
	{
		Base.dropVisibleText(getRoomNos(), getCellType("HotelData", 3, 0));
	}
	public static void CheckIn()
	{
		Base.Input(getCheckinDate(), getCellType("HotelData", 4, 0));
	}
	public static void CheckOut()
	{
		Base.Input(getCheckOutDate(), getCellType("HotelData", 5, 0));
	}
	public static void Adult()
	{
		Base.dropVisibleText(getAdult(), getCellType("HotelData", 6, 0));
	}
	public static void Children()
	{
		Base.dropVisibleText(getchildren(), getCellType("HotelData", 7, 0));
	}
	public static void Submit()
	{
		Base.clickElement(getSubmit());
	}


}
