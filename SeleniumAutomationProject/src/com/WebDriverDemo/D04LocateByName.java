package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D04LocateByName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver=new ChromeDriver();
	       
	      driver.get("https://www.saucedemo.com/");//always pass the url in absolute format like it
	      //(should always starts with // ) absolute url starts with http
	      
	      driver.manage().window().maximize();
	      
	      
	   WebElement userName=driver.findElement(By.name("user-name"));
	      
	   userName.sendKeys("Raziya");
	   
	   
	   WebElement Password=driver.findElement(By.name("password"));
	      
	   Password.sendKeys("Raziya123");
	   
	   WebElement button=driver.findElement(By.name("login-button"));
	   
	   button.click();
	   
	     // driver.close();//if u get socket exception neglect it
	      //driver.close method will close the browser window opened by current webdriver object
	      //two browser modes are restore and maximise mode
	      
		
	}

}
