package stepDefinations;

//import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CoverFoxCarBikeHealthInsurance {
//	@Given("I am on home page")
//	public void i_am_on_home_page() {
//	    // Write code here that turns the phrase above into concrete actions
//	    System.out.println("I am on Home Page");
//	}
//
//	@When("I click on get started button")
//	public void i_click_on_get_started_button() {
//	    // Write code here that turns the phrase above into concrete actions
//		 System.out.println("I am clicking on get started button");
//	}
//
//	@When("I click on next button")
//	public void i_click_on_next_button() {
//	    // Write code here that turns the phrase above into concrete actions
//		  System.out.println("I am clicking on next button");
//	}
//
//	@When("I provide age as {string} and click on next button.")
//	public void i_provide_age_as_and_click_on_next_button(String age) {
//	    // Write code here that turns the phrase above into concrete actions
//		System.out.println("I provide age as "+age+" and click on next button");
//	}
//
//	@When("I provide pincode as {string},mobNumber as {string} and click on continue button")
//	public void i_provide_pincode_as_mob_number_as_and_click_on_continue_button(String pincode, String mobNum) {
//	    // Write code here that turns the phrase above into concrete actions
//		System.out.println("I provide pincode as "+pincode+" mobileNumber as "+mobNum+" and click on continue button ");
//	}
//
//	@Then("matching Health Insurance Plans should be displayed as {string}")
//	public void matching_health_insurance_plans_should_be_displayed_as(String result) {
//	    // Write code here that turns the phrase above into concrete actions
//		 System.out.println("matching Health Insurance Plan should be displayed as "+result);
//	}

	@When("I click on carInsurance button")
	public void i_click_on_car_insurance_button() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("I click on carInsurance button");
	}

	@When("I provide valid RTO number and click on view quotes button")
	public void i_provide_valid_rto_number_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I provide valid RTO number and click on view quotes button");
	}

	@When("I provide valid details and click on view quotes button")
	public void i_provide_valid_details_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I provide valid details and click on view quotes button");
	}

	@Then("I should get plan details")
	public void i_should_get_plan_details() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("I should get plan details");
	}

	@When("I click on bikeInsurance button")
	public void i_click_on_bike_insurance_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I click on bikeInsurance button");
	}
}
