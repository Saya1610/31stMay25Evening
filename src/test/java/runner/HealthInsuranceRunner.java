package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		//give feature file path
		features = {"C:\\Users\\sayal\\eclipse-workspace\\coverFoxFramewok\\src\\test\\resources\\CoverFoxFeature\\CoverFoxHealthInsurance.feature"},
		//features = {"C:\\Users\\sayal\\eclipse-workspace\\coverFoxFramewok\\src\\test\\resources\\CoverFoxFeature"},
		glue = {"stepDefinations","hooks"},
		plugin = {"pretty","html:target/cucumberReports/reports.html"},
		publish = true,
		//tags="@login "+ "or @createAccount",
		//tags="@createAccount and @register"
		dryRun=false
		)
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests {

}
