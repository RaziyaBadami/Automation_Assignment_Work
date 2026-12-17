package com.WebDriverDemo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class getPageSource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//Lenovo//Download\\geckodriver.exe");
		      WebDriver driver = new FirefoxDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://www.google.com/"); 
		     //driver.get ("https://www.tutorialspoint.com/about/about_careers.htm");
		      //get page source
		      String p = driver.getPageSource();
		      System.out.println("Page Source is : " + p);
		     // driver.close();
	}

}
