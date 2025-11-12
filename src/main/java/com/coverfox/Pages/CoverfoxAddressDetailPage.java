package com.coverfox.Pages;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxAddressDetailPage {
	//webelement
	@FindBy(xpath="//input[@class='mp-input-text']") private WebElement pincodeField;
	@FindBy(xpath="//input[@placeholder='Your mobile number']") private WebElement mobileNumberField;
	@FindBy(xpath="//div[text()='Continue']") private WebElement continueButton;
	@FindBy(xpath="//div[contains(text(),'pincode ')]") private WebElement pincodeerrormsg;
	@FindBy(xpath="//div[contains(text(),'mobile ')]")private WebElement mobNumerrormsg;
	//constructor
	public CoverfoxAddressDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	//methods
	public void enterpincodeNumber(String pincode) throws EncryptedDocumentException, IOException
	{
//		System.out.println("Entering pincode...");
//		pincodeField.sendKeys(CommonMethods.readDataFromExcel("coverFox", 0, 1));
		pincodeField.sendKeys(pincode);
		System.out.println("entering pin code value is "+pincode);
	}
	public void entermobileNumber(String mobNum) throws EncryptedDocumentException, IOException
	{
		mobileNumberField.sendKeys(mobNum);
		System.out.println("Entering mobile number..."+mobNum);
		//mobileNumberField.sendKeys(CommonMethods.readDataFromExcel("coverFox", 0, 2));
		
	}
	public void clickOnContinueButton() throws InterruptedException
	{
		continueButton.click();
		System.out.println("clicking on continue button");
	}
	
	public String getPincodeErrorMsg() {
		return pincodeerrormsg.getText();
		
	}
	
	public String getMobileErrorMsg()
	{
		return mobNumerrormsg.getText();
	}
}
