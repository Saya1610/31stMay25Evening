package com.coverfox.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {

	public static void getScreenshot(WebDriver driver,String screenShotName) throws IOException
	{
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String timeStamp=new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss").format(new Date());
		//String path = System.getProperty("user.dir");
		File dest = new File(".\\Screenshots\\"+screenShotName+"_"+timeStamp+".png");
		System.out.println("taking screenshot and saving at location..."+dest);
		System.out.println("ScreenshotName "+screenShotName);
		FileHandler.copy(src, dest);
	}
	public static void scrollIntoView(WebDriver driver,WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		System.out.println("scrolling into view..."+element.getText());
	}
	public static void waitForElementExplicitly(WebDriver driver,long waitTime,WebElement webelement)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofMillis(waitTime));
		wait.until(ExpectedConditions.visibilityOf(webelement));
		System.out.println("waiting for element for "+waitTime);
	}
	public static void waitForImplicitly(WebDriver driver,long waitTime)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));
		System.out.println("implicitly wait for.."+waitTime);
		
	}
	public static String readDataFromPropertiesFile(String key) throws IOException 
	{
		Properties obj=new Properties();
		FileInputStream myFile=new FileInputStream("C:\\Users\\sayal\\eclipse-workspace\\coverFoxFramewok\\src\\main\\resources\\config\\config.properties");
		obj.load(myFile);
		String value = obj.getProperty(key);
		System.out.println("reading"+key+"and value is "+value);
		return value;
	}
	public static String readDataFromExcel(String sheetName,int row,int cell) throws EncryptedDocumentException, IOException 
	{
		FileInputStream myFile=new FileInputStream("C:\\Users\\sayal\\eclipse-workspace\\SeleniumProject_May31st\\Book1.xlsx");
		Sheet mySheet = WorkbookFactory.create(myFile).getSheet(sheetName);
		String testData = mySheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("reading data from excel "+testData);
		return testData;
	}
	public static void handleDropDownUsigVisibleText(WebElement element,String visibleText)
	{
		Select select=new Select(element);
		select.selectByVisibleText(visibleText);
		System.out.println("handling dropdown,value is"+visibleText);
	}
	
}
