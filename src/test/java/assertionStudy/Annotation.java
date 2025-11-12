package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation {
  @Test
  public void resultValidation() {
	  Reporter.log("running result validation",true);
 }
  @BeforeMethod
  public void provideAddressField()
  {
	  Reporter.log("Providing Pincode & mob Num",true);
  }
  @AfterMethod
  public void clearHistory()
  {
	  Reporter.log("clearing browser History",true);
  }
  @BeforeClass
  public void provideMemberDetails()
  {
	  Reporter.log("providing member details",true);
  }
  @AfterClass
  public void tesrDown()
  {
	  Reporter.log("close browser",true);
  }
  @BeforeTest
  public void beforeTest()
  {
	  Reporter.log("Before test running",true);
  }
  @AfterTest
  public void afterTest()
  {
	  Reporter.log("after method running",true);
  }
  @BeforeSuite
  public void beforeSuite()
  {
	  Reporter.log("before suite running",true);
  }
  @AfterSuite
  public void afterSuite()
  {
	  Reporter.log("after suite running",true);
  }
}
