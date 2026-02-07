package automation.Assertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ToUnderstandHardAssert {
   
	@Test()
	public void validLogin()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		String expectedWelcomepageTitle = "Demo Web Shop"; // if i will give space it will not match 
		String unxpectedLoginepageTitle = "Demo Web Shop. Login";
		
		Assert.assertEquals(driver.getTitle(), expectedWelcomepageTitle, "Welcome page is not displayed");
		
		//driver.findElement(By.)
	}
}
