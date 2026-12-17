package com.Assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment_getPageSource_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//	
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		//C:\Users\lenovo\Downloads
		      WebDriver driver = new FirefoxDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://www.google.com/"); 
		     //driver.get ("https://www.tutorialspoint.com/about/about_careers.htm");
		      //get page source
		    //  String p = driver.getPageSource();//In Selenium WebDriver, the getPageSource() method retrieves the entire
		      //page source of the current web page, including the HTML content. It returns the source code of the
		      //page as a string.
		     // System.out.println("Page Source is : " + p);
		      
		      String t=driver.getTitle();//The getTitle() method in Selenium WebDriver is used to retrieve the title of 
		      //the current web page, which is useful for validating that the browser has navigated to the correct page. 
		      //It is commonly used in assertions within automated tests to ensure that the expected page has loaded. 
		      
		      
		      System.out.println("Page Title is : " + t);
		      
		     // driver.close();
		
		
	}

}
