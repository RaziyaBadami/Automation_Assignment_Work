package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Login_Logout_06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new FirefoxDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://practicetestautomation.com/practice-test-login/"); 
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		driver.findElement(By.xpath("/html/body/div/div/section/div/div/article/div[2]/div/div/div/a")).click();
	    System.out.println("Logged out Successfully");	
	}

}
