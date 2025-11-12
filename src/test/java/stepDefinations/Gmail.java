package stepDefinations;

import java.util.List;
import java.util.Map;

import org.testng.Reporter;

import io.cucumber.java.en.*;

public class Gmail {
	@Given("I am on login page")
	public void i_am_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	    Reporter.log("I am on login page", true);
	}

	@When("I provide details and click on login button")
	public void i_provide_details_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
	  //read in the table using List
		List<List<String>> testListData = dataTable.asLists();//entire table
		List<String> user1 = testListData.get(1);//1st data
		String userName1 = user1.get(0);//getting user1's username
		String password1 = user1.get(1);//getting user1's password
		String msg1 = user1.get(2);//getting user 1's msg
		Reporter.log(userName1, true);
		Reporter.log(password1, true);
		Reporter.log(msg1, true);
		List<Map<String, String>> testMapData = dataTable.asMaps();
		System.out.println("=======================");
		System.out.println(testMapData.get(1).get("userName"));
		System.out.println(testMapData.get(1).get("password"));
		System.out.println(testMapData.get(1).get("msg"));
		System.out.println("========================");
	}

	@Then("I should navigate to inbox")
	public void i_should_navigate_to_inbox() {
	    // Write code here that turns the phrase above into concrete actions
	    Reporter.log("I should navigate to inbox", true);
	}
}
