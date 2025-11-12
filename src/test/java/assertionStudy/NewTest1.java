package assertionStudy;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NewTest1 {
  @Test
  public void f() {
	  
	 //String url="https://www.coverfox.com/";
	 // String url=null;
	  //Assert.assertNotNull(url,"url is not null TC Failed");
	  //Assert.assertNull(url,"url is not null TC Failed");
	 // Assert.fail();
	  
	  String a="test";
	  String b="test";
	  Assert.assertEquals(a, b,"a and b are not equal TC Failed");
  }
  
}
