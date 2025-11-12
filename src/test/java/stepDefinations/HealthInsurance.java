package stepDefinations;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
//import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.coverfox.DriverConfig.DriverFactory;
import com.coverfox.Pages.CoverFoxHealthPlanPage;
import com.coverfox.Pages.CoverFoxHomePage;
import com.coverfox.Pages.CoverFoxMember_DetailsPage;
import com.coverfox.Pages.CoverFoxResultPage;
import com.coverfox.Pages.CoverfoxAddressDetailPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurance {
	CoverFoxHomePage coverfoxHomePage=new CoverFoxHomePage(DriverFactory.getDriver());
	CoverFoxHealthPlanPage coverfoxHealthPlanPage=new CoverFoxHealthPlanPage(DriverFactory.getDriver());
	CoverFoxMember_DetailsPage coverFoxMemberDetailsPage=new CoverFoxMember_DetailsPage(DriverFactory.getDriver());
	CoverfoxAddressDetailPage coverfoxAddressDetailPage=new CoverfoxAddressDetailPage(DriverFactory.getDriver());
	CoverFoxResultPage coverFoxResultPage=new CoverFoxResultPage(DriverFactory.getDriver());
	SoftAssert softassert=new SoftAssert();
	
	@Given("I am on home page")
	public void i_am_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I am on Home Page");
	}

	@When("I click on get started button")
	public void i_click_on_get_started_button() throws InterruptedException {
	    Thread.sleep(4000);
		 System.out.println("I am clicking on get started button");
		 coverfoxHomePage.clickOnGetStartedButton();
	}

	@When("I click on next button")
	public void i_click_on_next_button() throws InterruptedException {
	    Thread.sleep(4000);
	    System.out.println("I am clicking on next button");
	    coverfoxHealthPlanPage.clickOnNextButton();
	}

	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_click_on_next_button(String age) throws InterruptedException, EncryptedDocumentException, IOException {
	    Thread.sleep(4000);
	    System.out.println("I provide age as "+age+" and click on next button");
	    coverFoxMemberDetailsPage.handleAgeDropDown(age);
	    coverFoxMemberDetailsPage.clickOnNextButton();
	}

	@When("I provide pincode as {string},mobNumber as {string} and click on continue button")
	public void i_provide_pincode_as_mob_number_as_and_click_on_continue_button(String pincode, String mobNum) throws InterruptedException, EncryptedDocumentException, IOException {
	    Thread.sleep(4000);
		System.out.println("I provide pincode as "+pincode+" mobileNumber as "+mobNum+" and click on continue button ");
		coverfoxAddressDetailPage.enterpincodeNumber(pincode);
		coverfoxAddressDetailPage.entermobileNumber(mobNum);
		coverfoxAddressDetailPage.clickOnContinueButton();	
		//Assert.fail();
	}

	@Then("matching Health Insurance Plans should be displayed as {string}")
	public void matching_health_insurance_plans_should_be_displayed_as(String expResult) throws InterruptedException {
	   Thread.sleep(8000);
	   System.out.println("matching Health Insurance Plan should be displayed as "+expResult);
	   String actualResult=coverFoxResultPage.getMatchResultNumber();
	  // Reporter.log("actual result is "+actualResult,true);
//	   if(expResult.equals(actualResult)) {
//		   System.out.println("Matching result plans,TC passed");
//	   }
//	   else {
//		   System.out.println("No Matching Result Plans,TC failed");
//	   }
	   Assert.assertEquals(actualResult, expResult);
	}
	
	@When("I click on continue button")
	public void i_click_on_continue_button() throws InterruptedException {
	    Thread.sleep(4000);
	    coverfoxAddressDetailPage.clickOnContinueButton();	
	    
	}

	@Then("validate error messages")
	public void validate_error_messages() throws InterruptedException {
	    Thread.sleep(1000);
	    String actualErrorMsgPin = coverfoxAddressDetailPage.getPincodeErrorMsg();
	    Reporter.log("Pincode error message is: "+actualErrorMsgPin,true);
	   String actualErrorMsgMob = coverfoxAddressDetailPage.getMobileErrorMsg();
	   Reporter.log("Mobile number error message is: "+actualErrorMsgMob,true);
	  // Assert.fail();
	  String expectedErrorMsgPin="Please enter a valid pincode";
	  String expectedErrorMsgMob="Please enter a valid mobile no.";
	  softassert.assertEquals(actualErrorMsgPin, expectedErrorMsgPin,"Pincode error message is not matching");
	  Reporter.log("Pin error Message Validation is Completed",true);
	  softassert.assertEquals(actualErrorMsgMob, expectedErrorMsgMob,"Mobile number error message is not matching");
	  Reporter.log("Mobile error Message Validation is Completed",true);
	  softassert.assertAll();
	}
}
