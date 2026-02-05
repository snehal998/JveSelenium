package automation.testngframework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(automation.testngframework.MyListner.class)

public class TC_001_AddToCartTest  extends Basetest {

	@Test
	public void addTocart() 
	{
	
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		driver.findElement(By.partialLinkText("Cell phones")).click();
		WebElement addtocartbutton = driver.findElement(By.xpath("//a[text()='Smartphone']/../../..//input[@value='Add to cart' ]"));
		addtocartbutton.click();
		Reporter.log("Product has been added to in cart", true);
	}
}
