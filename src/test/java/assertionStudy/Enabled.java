package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
  @Test(enabled=true)
  public void f() {
  Reporter.log("f test",true);
 }
  @Test(enabled=false)
  public void b()
  {
	Reporter.log("b test",true);  
  }
}
