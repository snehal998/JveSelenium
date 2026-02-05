package webElementsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToPerformLoginClearAndKeys {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		WebElement EmailTextBox = driver.findElement(By.id("Email"));
		/*EmailTextBox.sendKeys("snehalgautam@45", Keys.CONTROL+"a"); //CNTRL+a select gmail
		Thread.sleep(2000);
		EmailTextBox.sendKeys(Keys.CONTROL+"c"); //CNTRL+c copy gmail
		Thread.sleep(5000);
		EmailTextBox.sendKeys(Keys.TAB, Keys.CONTROL+"v");  //Keys.TAB -> click on next tab & CNTRL+v paste gmail
		Thread.sleep(5000);
		EmailTextBox.clear();*/
		
		
		//2.Submit()
		EmailTextBox.sendKeys("snehalgautam@gmail.com",Keys.TAB, "Snehal@45");// Keys.ENTER i will not write bcoz there is end of the code & i perform submit()
        Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Log in']")).submit();
		}
}
