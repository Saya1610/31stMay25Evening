package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TimeOut {
  @Test(timeOut = 2000)
  public void login() throws InterruptedException {
	  Thread.sleep(1000);
	  Reporter.log("login test",true);
  }
}
