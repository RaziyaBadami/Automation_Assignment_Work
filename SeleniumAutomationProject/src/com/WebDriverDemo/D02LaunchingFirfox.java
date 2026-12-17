package com.WebDriverDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class D02LaunchingFirfox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		WebDriver driver=new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.iplt20.com/points-table");
		
		String s=driver.getTitle();
		
		System.out.println("Title is "+s);
		
		if(s.equals("Points Table"))
		
		{
		
			System.out.println("Test Case Passed!!!!!");
		}
		
		else
		
		{
		
			System.out.println("Title not matched");
		
		}
		
		//driver.close();
	
	
	}

}
