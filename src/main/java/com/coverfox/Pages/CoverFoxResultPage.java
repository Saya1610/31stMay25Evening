package com.coverfox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxResultPage {
	//webelement
	@FindBy(xpath="//div[contains(text(),'Insurance Plans')]") private WebElement resultValue;
	//constructor
	public CoverFoxResultPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	//method
//	public void gettingText() throws IOException
//	{
//		resultValue.getText();
//	}
	public String getMatchResultNumber()
	{
		String result = resultValue.getText();
		System.out.println("fetching matching result");
		 String[] temp = result.split(" ");
		String finalresult=temp[0];
		return finalresult;
	}
}
