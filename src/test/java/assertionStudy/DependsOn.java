package assertionStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
  @Test
  public void login() {
	  Assert.fail();
	  Reporter.log("login test",true);
  }
  @Test(dependsOnMethods = {"login"},priority = -9)
  public void payment()
  {
	  Reporter.log("Payment test",true);
  }
  @Test
  public void c()
  {
	  Reporter.log("C test",true);
  }
}
