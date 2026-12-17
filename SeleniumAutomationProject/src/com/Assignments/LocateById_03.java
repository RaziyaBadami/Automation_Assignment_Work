package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateById_03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		//3.	Open https://www.saucedemo.com/
			//a.	Enter user name as standard_user
			//b.	Enter password as secret_sauce
			//c.	Click on Login button
			//d.	Check whether the login is successful or not and display the message as test case pass or fail
			//Use Id Locator

		
		
		
		
		
		 WebDriver driver=new ChromeDriver();
		 
		// driver.get("https://www.echotrak.com/Login.aspx?Returnur-%2f/");
		// WebElement userName=driver.findElement(By.id("username"));
	      
			// userName.sendKeys("Raziya");
			   
			   
			 //WebElement Password=driver.findElement(By.id("password"));
			      
			 // Password.sendKeys("Raziya@123");
			   
			  //WebElement button=driver.findElement(By.id("submit"));
			   
			  // button.click();
		 
		 

		 driver.get("https://www.saucedemo.com");
	      //(should always starts with // ) absolute url starts with http
	      
	      driver.manage().window().maximize();
	      
	      String title=driver.getTitle();
	      System.out.println("Title of the page is "+title );
	      
	      
	      WebElement username=driver.findElement(By.id("user-name"));
	      WebElement password=driver.findElement(By.id("password"));
	      
	     username.sendKeys("standard_user");
	     password.sendKeys("secret_sauce");		  
	    		  
	      WebElement btn=driver.findElement(By.id("login-button"));
		
	      btn.click();
	      
	      String CurrentTitle=driver.getCurrentUrl();
	      
	      System.out.println("Current Url is: "+CurrentTitle);
	      // Verify condition without framework Assert methods
	        if (title.equals(driver.getCurrentUrl())) {
	            System.out.println("TEST CASE RESULT: Failed");
	        } else {
	            System.out.println("TEST CASE RESULT: PASSED");
	            // Forces the test runner (like TestNG/JUnit) to catch the failure
	           // throw new Exception("Title mismatch! Expected '" + expectedTitle + "' but got '" + actualTitle + "'");
	        }
	      
	      
	      
	      
	}

}
