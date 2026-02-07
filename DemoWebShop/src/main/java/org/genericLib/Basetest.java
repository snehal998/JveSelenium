package org.genericLib;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.pomRepository.BasePage;
import org.pomRepository.LoginPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Basetest implements FrameWorkConstants{

	public static WebDriver driver;

	@BeforeClass
	public void browserSetUP() {
		
		String browserVlue = Flib.getPropertyValue(PROPERTIES_PATH_MAIN,"browser");
		String url = Flib.getPropertyValue(PROPERTIES_PATH_MAIN,"url");
		
		if(browserVlue.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(browserVlue.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
		
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	
	@BeforeMethod //change
	public void login()
	{
		String email= Flib.getPropertyValue(PROPERTIES_PATH_MAIN,"email");
		String password= Flib.getPropertyValue(PROPERTIES_PATH_MAIN,"password");
		
		BasePage bp = new BasePage(driver);
		bp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getLoginEmailTB().sendKeys(email);
		lp.getLoginPasswordTB().sendKeys(password);
		lp.getLoginButton().click();
		
	}
	@AfterMethod
	public void logout() 
	{
		BasePage bp = new BasePage(driver);
		bp.getLogoutLink().click();
	}

	@AfterClass
	public void browserTeardown() {
		driver.quit();
	}
}
