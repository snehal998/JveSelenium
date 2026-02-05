package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendKeysWebPassingDataInOrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		WebElement UsernameTextBox = driver.findElement(By.name("username"));
		WebElement PasswordTextBox = driver.findElement(By.name("password"));
		
		Actions actions = new Actions(driver);
		//1.sendKeys(WebElement, CharSequence)(mostly we used this)
		//keyDown(Keys.ENTER) --> if we not used this then cursor will gos to password but it will blink on username and bcz of that it will written password in usernametextbox
		//so thats why we keydow to pass and enter ,keyDown(Keys.ENTER)
		actions.sendKeys(UsernameTextBox, "Admin").sendKeys(PasswordTextBox, "admin123").keyDown(Keys.ENTER).perform();
		
		//2.sendKeys(CharSequence..data)
		//actions.moveToElement(UsernameTextBox).sendKeys("Admin").moveToElement(PasswordTextBox).click().sendKeys("admin123").keyDown(Keys.ENTER).perform();
	}

}
//duration is a class
//keybord event 1.sendkeys(WebElement, CharSequ..data):Action sendkeys accept webelement and pass the data