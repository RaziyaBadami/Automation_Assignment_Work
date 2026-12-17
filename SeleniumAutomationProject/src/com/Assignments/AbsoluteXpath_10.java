package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AbsoluteXpath_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//10.	Open https://www.saucedemo.com/
			//a.	Enter user name as standard_user
			//b.	Enter password as secret_sauce
			//c.	Click on Login button
			//d.	Check whether the login is successful or not and display the message as test case pass or fail
			//Use Absolute XPath

		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://www.saucedemo.com/"); 
		   //  /html/body/div/div/div[2]/div/div/div/form/div/input[1]
		    
		     driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div/form/div/input[1]")).sendKeys("standard_user");
		     
		    // driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[1]/input[1]")).sendKeys("standard_user");
		   
		     
		     //  /html/body/div/div/div[2]/div/div/div/form/div[2]/input
		     
		     driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div/form/div[2]/input")).sendKeys("secret_sauce");
		     
		     //driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[2]/input[1]")).sendKeys("secret_sauce");
		     
		     // /html/body/div/div/div[2]/div/div/div/form/input
		     
		     driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div/form/input")).click();
		     
		    // driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/input[1]")).click();
		
		
	}

}
