package assertionStudy;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void a() {
//	  String a="Test";
//	  String b="Test";
//	  String c="Test1";
//	  Assert.assertEquals(a, b,"a and b are equal TC Failed");
//	  Assert.assertEquals(a, c,"a and c are not equal TC Failed");
	  
	  boolean result=true;
	  //boolean result=false;
	  //Assert.assertEquals(result, "result is false TC Failed");
	  Assert.assertEquals(result, "result is true TC Failed");
  }
 
}
