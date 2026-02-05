package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogicalOrLogicalAnd {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/sneha/Downloads/XpathLogicalAnd.html");
		//locating element using xpath by logical or
		WebElement firstNameTextBox = driver.findElement(By.xpath("//input[@id='f-name' or @name='first']"));
		firstNameTextBox.clear();
		firstNameTextBox.sendKeys("snehal");
		//locating element using xpath by logical or
		WebElement femaleradiobutton = driver.findElement(By.xpath("//input[@name='gender' and @value='F']"));
		femaleradiobutton.click();

	}

}
