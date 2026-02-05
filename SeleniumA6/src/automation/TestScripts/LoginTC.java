package automation.TestScripts;

import static automation.genericUtilities.FrameWorkConstants.PROPERTIES_PATH;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import automation.genericUtilities.Flib;

public class LoginTC {

	public static void main(String[] args) 
	{
		String url = Flib.getPropertyValue("url"); //We Getting value from propertirs file , Flib we used coz we write steps in Flib file like - File file = new File(PROPERTIES_PATH);
		//to avoid repetation we used Flib, //Test only asks for the value, it doesn’t care how Flib gets it so that why we use flib coz flib has the steps
		String email = Flib.getPropertyValue("email"); 
		String password = Flib.getPropertyValue("password");
		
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

//1.automation.dataDrivenTesting , basic
//2.automation.genericUtilities(METHOD), main
//3.automation.TestScript
