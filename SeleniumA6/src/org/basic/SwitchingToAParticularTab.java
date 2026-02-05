package org.basic;



import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingToAParticularTab {

	public static void main(String[] args) throws InterruptedException {
		
		String expectedUrl ="https://www.rolex.com/";
				
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.fossil.com/en-in");
		//1.capturing the window id or handle to parent or main tab
		String parentWindowID = driver.getWindowHandle();
		System.out.println(parentWindowID);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://jokerandwitch.com/");
		
		//2.it open new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.rolex.com/");
		
		//2.it open new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.timexindia.com/");
		
		//____________________________________________//
		
	
		Set<String>  allWindowIDs = driver.getWindowHandles();
		for(String windowId :  allWindowIDs)
		{
			//selects the current window
			driver.switchTo().window(windowId);
			Thread.sleep(2000);
			
			//gives URL of that window
			String actualURL = driver.getCurrentUrl();
			//OUTPUT:- System.out.println(actualURL);
			//CFA1D7BAAAD7AD2A9B7F45AA956626E8
			//https://www.fossil.com/en-in/
			//https://jokerandwitch.com/
			//https://www.rolex.com/
			//https://www.timexindia.com/
			
			
			//condition to break loop and stop switching
			if(expectedUrl.equals(actualURL))
			{
				break;
			}
			//each and every url is current url it will matches the expected url and stop
		}
		
	}

}
//Inside the loop:

//1.Selenium switches to each window one by one (in whatever order it got them).

//2.On each switch, it gets the current URL (driver.getCurrentUrl()).

//3.Then it compares it with expectedUrl (Rolex).
