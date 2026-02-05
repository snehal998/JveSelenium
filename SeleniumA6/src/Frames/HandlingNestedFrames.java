package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingNestedFrames {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/nestedframes");
        //switching to the parent frame from main page
		driver.switchTo().frame("frame1");
		
		String text1 = driver.findElement(By.tagName("body")).getText();
		System.out.println(text1);
		
		//switching to the child frame from main page
		driver.switchTo().frame(0);
		String text2 = driver.findElement(By.tagName("p")).getText();
		System.out.println(text2);
		
		//switching to the parent frame from main page
		driver.switchTo().parentFrame();
		String text3 = driver.findElement(By.tagName("body")).getText();
		System.out.println(text3);
		
		//switching back to main page
		driver.switchTo().defaultContent();
	}

}
