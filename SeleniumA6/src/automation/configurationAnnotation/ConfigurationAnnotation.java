package automation.configurationAnnotation;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {

	@Test
	  public void testCase1() {
		  Reporter.log("this is @TestCase1", true);
	  }
		
	  @BeforeMethod
	  public void beforeMethod() {
		  Reporter.log("this is @BeforeMethod", true);
	  }
	  @BeforeClass
	  public void beforeclass() {
		  Reporter.log("this is @Beforeclass", true);
	  }
	  
	  @BeforeTest
	  public void beforeTest() {
		  Reporter.log("this is @BeforeTest", true);
	  }
	  
	  @BeforeSuite
	  public void beforeSuit() {
		  Reporter.log("this is @BeforeSuit", true);
	  }
	  
	  @AfterSuite
	  public void afterSuit() {
		  Reporter.log("this is @afterSuit", true);
	  }
	  @Test
	  public void testCase2() {
		  Reporter.log("this is @testCase2", true);
	  }
	  
	  @AfterTest
	  public void afterTest() {
		  Reporter.log("this is @AferTest", true);
	  }
	  
	  @AfterClass
	  public void afterClass() {
		  Reporter.log("this is @AfterClass", true);
	  }
	  
	  @AfterMethod
	  public void afterMethod() {
		  Reporter.log("this is @AfterMethod", true);
	  }
	  
	  @Test
	  public void testCase3() {
		  Reporter.log("this is @TestCase3", true);
	  }
}
