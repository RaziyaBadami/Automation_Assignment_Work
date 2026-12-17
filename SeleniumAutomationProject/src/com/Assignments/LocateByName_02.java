package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByName_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		 WebDriver driver=new ChromeDriver();
	       
		 driver.get("https://practicetestautomation.com/practice-test-login/");
		 
	     // driver.get("https://www.saucedemo.com/");//always pass the url in absolute format like it
	      //(should always starts with // ) absolute url starts with http
	      
	      driver.manage().window().maximize();
	      
	      
	   WebElement userName=driver.findElement(By.name("username"));
	      
	   userName.sendKeys("Raziya");
	   
	   
	   WebElement Password=driver.findElement(By.name("password"));
	      
	   Password.sendKeys("Raziya@123");
	   
	   WebElement button=driver.findElement(By.id("submit"));//We have used id attribute as there is no name attribute for this control
	   
	   button.click();
	   
	}

}
