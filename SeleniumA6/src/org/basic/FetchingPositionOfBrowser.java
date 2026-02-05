package org.basic;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingPositionOfBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver  = new ChromeDriver();
        driver.get("https://shariefbhai.com/");
         Point position = driver.manage().window().getPosition();
         System.out.println(position);
         System.out.println("X :"+position.getX());
         System.out.println("Y :"+position.getY());
   
         
         //NEW POSITION
           Point targetPosition = new Point(-200, 300);
           driver.manage().window().setPosition(targetPosition);
	}
	

}
