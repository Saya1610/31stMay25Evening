package assertionStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import net.bytebuddy.build.Plugin.Factory.UsingReflection.Priority;

public class Keywords {
//  @Test(invocationCount=2)
//  public void a() {
//	  WebDriver driver=new ChromeDriver();
//	  driver.get("https://www.coverfox.com/");
//  }
	@Test(priority = 1)
	public void b()
	{
		Reporter.log("b test",true);
	}
	@Test
	public void a() {
		Reporter.log("a test",true);
	}
	@Test(priority = 1 )
	public void c()
	{
		Reporter.log("c test",true);
	}
}
