package com.execution;
import com.base.Base;

public class SelectHotel_Execution extends SearchHotel_Execution{
	public static void Button()
	{
		Base.clickElement(getButton());
	}
	public static void Continue()
	{
		Base.clickElement(getcontinue());
	}
	}
