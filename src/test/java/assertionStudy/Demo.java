package assertionStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
  @Test
  public void f() {
	  String actual="test";
	 // String expected ="test";
	  String expected ="tesT";
//	  if(actual.equals(expected))
//	  {
//		  System.out.println("TC Passed");
//	  }
//	  else
//	  {
//		  System.out.println("TC Failed");
//	  }
	  //Assert.assertEquals(actual, expected,"TC Passed");
	  Assert.assertEquals(actual, expected.toLowerCase(),"TC Passed");
	  Reporter.log("TC Passed",true);
  }
}
