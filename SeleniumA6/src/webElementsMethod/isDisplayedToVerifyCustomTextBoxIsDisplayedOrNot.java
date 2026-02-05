package webElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayedToVerifyCustomTextBoxIsDisplayedOrNot {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement customGenderTextBox = driver.findElement(By.id("custom_gender"));
		
		//if(!customGenderTextBox.isDisplayed())
		if(customGenderTextBox.isDisplayed())
		{
			
		}
		else
		{
			driver.findElement(By.xpath("//label[text()='Custom']/input")).click();
		}
		customGenderTextBox.sendKeys("LBQT+");
	}

}
