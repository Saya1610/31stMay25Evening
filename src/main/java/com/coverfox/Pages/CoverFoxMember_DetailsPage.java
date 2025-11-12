package com.coverfox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coverfox.Utils.Utility;

public class CoverFoxMember_DetailsPage {
	//variable
	@FindBy(id="Age-You") private WebElement ageDropDown;
	@FindBy(xpath = "//div[text()='Next']") private WebElement nextButton;
	//constructor
	public CoverFoxMember_DetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	//method
	public void handleAgeDropDown(String age) throws EncryptedDocumentException, IOException
	{
//		Select select=new Select(ageDropDown);//inside common methods
//		System.out.println("handling age dropdown");
		//select.selectByVisibleText(CommonMethods.readDataFromExcel("coverFox", 0, 0));
		//ageDropDown.click();
		Utility.handleDropDownUsigVisibleText(ageDropDown," "+age+" years ");
	}
	public void clickOnNextButton()
	{
		nextButton.click();
		System.out.println("Clicking on next button");
	}
	
}
