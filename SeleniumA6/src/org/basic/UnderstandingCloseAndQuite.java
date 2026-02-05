package org.basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnderstandingCloseAndQuite {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.in/");
		
		//2.it open new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://in.kalkifashion.com/");
		
		//2.it open new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.purplle.com/");
		
		Thread.sleep(2000);
		driver.close();
		
		Thread.sleep(2000);
		driver.close();
	}

}
