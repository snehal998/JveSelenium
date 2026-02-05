package org.basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingToParentTab {

	public static void main(String[] args) {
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
		
		//3.switching to parent tab using the parent tabs window id
		driver.switchTo().window(parentWindowID);
		
		
		//this give the parent window id
	}

}

//window(string wondowhandle):WebDriver //window(parentWindowID);
//if one parent window open and in there parent window there aare many tab open 2. and i also open new window 3. and then control goes to parent window