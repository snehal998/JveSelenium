package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingClickAndHoldNReleaseEventDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/sneha/Downloads/DragDrop.html");
		
		Actions actions= new Actions(driver);
		WebElement capital = driver.findElement(By.xpath("//div[text()='Washington']"));
		WebElement country = driver.findElement(By.xpath("//div[text()='United States']"));
		//.sleep(5000);//indivisual seprate method
		
		//Type1 method
		//actions.clickAndHold(capital).release(country).perform();
		//Type2 method
		actions.moveToElement(capital).clickAndHold().moveToElement(country).release().perform();

	}

}
