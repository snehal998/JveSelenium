package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingDragAndDrop2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/sneha/Downloads/DragDrop.html");
		//TYPE-2
		//WebElement draggable = driver.findElement(By.xpath("//div[text()='Seoul']"));
		//WebElement droppable = driver.findElement(By.xpath("//div[text()='Italy']"));
		/*WebElement draggable = driver.findElement(By.xpath("//div[text()='Oslo']"));
		WebElement droppable = driver.findElement(By.xpath("//div[text()='Norway']"));
		Thread.sleep(5000);
		Actions actions= new Actions(driver);
		actions.dragAndDrop(draggable, droppable).perform();*/
		
		//TYPE-2
		Actions actions= new Actions(driver);
		for(int i=1; i<=7; i++)
		{
			WebElement capital = driver.findElement(By.id("box"+i));
			WebElement country = driver.findElement(By.id("box10"+i));
			actions.dragAndDrop(capital, country).perform();
		}
		
	}

}
