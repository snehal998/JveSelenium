package TestNG.annotation.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//Helper Attribute-priority
public class PriorityOnTC {

	String url ="https://demowebshop.tricentis.com/";
	String gender ="male";
	String firstName ="Dhruvnath";
	String lastName ="Natraj";
	String email ="dhruvnatraj123@gmail.com";
	String password ="DhruvNata@123";
	// when we used invocationCount then we used threadPoolSize it execute parallaly , here we give Count=3 size=2 so it execute 2 times
	@Test(priority = 1, invocationCount=3, threadPoolSize=2)//threadPoolSize decides how many test executions can run at the same time (in parallel).
	public void register() //non static method
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        
        driver.findElement(By.linkText("Register")).click();
        
        if(gender.equalsIgnoreCase("male"))
        {
        	driver.findElement(By.id("gender-male")).click();
        }
        else
        {
        	driver.findElement(By.id("gender-female")).click();
        }
        driver.findElement(By.id("FirstName")).sendKeys(firstName);
        driver.findElement(By.id("LastName")).sendKeys(lastName);
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
        driver.findElement(By.id("register-button")).click();
	}
	
	@Test(priority = 2)
	public void login() //non static method
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
	
}
//we saw 4 browser coz 2 browsers → register (runs parallel), 1 browser → register (next run starting), 1 browser → login