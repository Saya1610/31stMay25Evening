package com.coverfox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHealthPlanPage {
	//variable-webelement
	@FindBy(xpath="//div[text()=' Next ']") private WebElement nextButton;
	//constructor
	public CoverFoxHealthPlanPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void clickOnNextButton()
	{
		nextButton.click();
		System.out.println("Clicking on next button");
	}
}
