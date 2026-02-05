package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingMouseHoverEventInDWS {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement electronicsLink = driver.findElement(By.partialLinkText("ELECTRONICS"));
		Actions action = new Actions(driver);
		action.moveToElement(electronicsLink).perform();
		//action.moveToElement(electronicsLink)

	}

}
//cursore 0 pe rahega wahase vo move hoga Webelement pe fir click hoga click(WebElement toget)
//click() ke liye firtst MoveToElement(WebElement target) method use krna hoga fir click() use kr skte
//cursore move to element

