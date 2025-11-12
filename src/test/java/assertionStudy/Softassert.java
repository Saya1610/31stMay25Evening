package assertionStudy;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softassert {
	  SoftAssert softAssert = new SoftAssert();
  @Test
  public void a() {
	  String url="abc";
	  //String url=null;
	  softAssert.assertNotNull(url);
	  String a="test";
	  String b="test";
	  softAssert.assertEquals(a, b); 
	  softAssert.assertAll();
  }
}
