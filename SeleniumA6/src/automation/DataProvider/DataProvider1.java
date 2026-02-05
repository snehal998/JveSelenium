package automation.DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {

	@DataProvider(name = "credentials")
	public String [][] dataProviderMethod() //return k vjh se error aayega lekin jb return likhengey toh chala jayega
	{
		String [] [] data = {
				               {"qspider@gmail.com","Qspider@123"}, //2 dimentional array return type string
				               {"jspider@gmail.com","Jspider@123"},
				               {"pypider@gmail.com","PY-spider@123"}
		                    };
		
		return data;
	}
	
	@Test(dataProvider = "credentials", dataProviderClass = automation.DataProvider.DataProvider1.class)
	public void login(String email, String password) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(500);
		driver.findElement(By.id("Email")).sendKeys(email);
		Thread.sleep(500);
		driver.findElement(By.id("Password")).sendKeys(password);
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}
