package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D05LocateById {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver=new ChromeDriver();
	       
	     // driver.get("https://www.practicetestautomation.com/practice-test-login/");//always pass the url in absolute format like it
	    //  driver.get("https://www.google.com/");
	      driver.get("https://www.echotrak.com/Login.aspx?Returnur-%2f/");
	      //(should always starts with // ) absolute url starts with http
	      
	      driver.manage().window().maximize();
	      
	    //  WebElement searchBox=driver.findElement(By.className("gLFyf"));
	      
	   //   WebElement searchBox=driver.findElement(By.id("input"));
	      WebElement username=driver.findElement(By.className("form-control"));
	      WebElement password=driver.findElement(By.className("form-control"));
	      
	      username.sendKeys("user name");
	      password.sendKeys("admin123");
	      	
	    		  
	    		  
	    WebElement btn=driver.findElement(By.className("btn btn-lg btn-block btn-primary"));
	    
	    btn.click();
	     // searchBox.sendKeys("Pattankodoli Yatra ");
	     
	      //searchBox.sendKeys(Keys.ENTER);
	      
	//   WebElement userName=driver.findElement(By.id("username"));
	      
	//   userName.sendKeys("Raziya");
	   
	   
	 //  WebElement Password=driver.findElement(By.id("password"));
	      
	  // Password.sendKeys("Raziya@123");
	   
	  // WebElement button=driver.findElement(By.id("submit"));
	   
	   //button.click();
		
	}

}
