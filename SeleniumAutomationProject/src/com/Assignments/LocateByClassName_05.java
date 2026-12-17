package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocateByClassName_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//5.	Open https://www.echotrak.com/Login.aspx?ReturnUrl=%2f
		//a.	Enter admin as user name
		//b.	Enter admin123 as password
		//c.	Click on Login button
	//	Use ClassName locator
		
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
       WebDriver driver = new FirefoxDriver();
		      
	   driver.manage().window().maximize();
		
	   driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
	   
	  // txtCustomerID
	  // txtPassword
	  driver.findElement(By.xpath("//input[@class='form-control' and @name='txtCustomerID']")).sendKeys("admin");
	   driver.findElement(By.xpath("//input[@class='form-control' and @name='txtPassword']")).sendKeys("admin123");
		driver.findElement(By.xpath("//input[@class='btn btn-lg btn-block btn-primary']")).click();
	}

}
