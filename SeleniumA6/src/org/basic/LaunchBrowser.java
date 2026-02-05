package org.basic;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class LaunchBrowser {

	public static void main(String[] args) {
		 // Setup ChromeDriver automatically
		//EdgeDriver cd= new EdgeDriver();
		
				Scanner sc = new Scanner(System.in);
				System.out.print("enter name of browser : ");
				
				String browserName = sc.next();
				WebDriver driver = null;
				
				if(browserName.equalsIgnoreCase("chrome"))
				{
					 driver = new ChromeDriver();
				}
				else if(browserName.equalsIgnoreCase("edge"))
				{
					driver = new EdgeDriver();
				}
				else if(browserName.equalsIgnoreCase("firefox"))
				{
					driver = new FirefoxDriver();
				}
				else
				{
					System.err.println("Invalid browser");
				}
				
				driver.get("https://www.zomato.com/");
				}

			
		}
