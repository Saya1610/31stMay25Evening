package hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import com.coverfox.DriverConfig.DriverFactory;
import com.coverfox.Utils.Utility;

import io.cucumber.java.After;
//import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
//import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class Hooks {
//@Before(order = 1)
//public void clearCatch1()
//{
//	System.out.println("clear catch from browser1");
//}
//@Before(order = 2)
//public void clearCatch2()
//{
//	System.out.println("clear catch from browser2");
//}
//@Before(order = 1)
//public void clearCatch3()
//{
//	System.out.println("clear catch from browser3");
//}
//@After(order = 1)
//public void clearHistory1()
//{
//	System.out.println("clear History from browser1");
//}
//@After(order = 2)
//public void clearHistory2()
//{
//	System.out.println("clear History from browser2");
//}

@Before
public void launchBrowser() throws IOException {
	DriverFactory.initBrowser(Utility.readDataFromPropertiesFile("browser"));
}
@After(order=1)
public void tearDown()
{
	DriverFactory.getDriver().quit();
	Reporter.log("closing Browser",true);
}
@After(order=2)
public void takeScreenShot(Scenario scenario) {
	boolean result = scenario.isFailed();
	if(result) {
		byte[] ss = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
		scenario.attach(ss, "image/png", scenario.getName());
		Reporter.log("taking Screenshot",true);
	}
}
}
