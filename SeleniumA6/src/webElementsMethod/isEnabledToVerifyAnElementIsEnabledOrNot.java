package webElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isEnabledToVerifyAnElementIsEnabledOrNot {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		WebElement textBox1 = driver.findElement(By.id("textbox1")); //Text Box with Preloaded Text
		System.out.println( textBox1.isEnabled()? "textBox1 is Enabled": "textBox1 is Disabled");
		
		WebElement textBox2 = driver.findElement(By.id("tb2")); //Disabled Text Box
		System.out.println( textBox2.isEnabled()? "textBox2 is Enabled": "textBox2 is Disabled");
	}

}
