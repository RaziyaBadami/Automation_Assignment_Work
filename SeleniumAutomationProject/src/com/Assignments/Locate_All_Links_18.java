package com.Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Locate_All_Links_18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new FirefoxDriver();
	         driver.manage().window().maximize();
        	driver.get("https://www.google.com");
        	List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        	for (WebElement link : allLinks) {
        	    System.out.println(link.getText() + " = " + link.getAttribute("href"));
        	}
		
	}

}
