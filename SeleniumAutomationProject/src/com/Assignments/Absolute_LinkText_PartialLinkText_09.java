package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Absolute_LinkText_PartialLinkText_09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//9.	Open https://practicetestautomation.com/practice-test-login/
			//a.	Enter user name as student
			//b.	Enter password as Password123
			//c.	Click on Login button
			//d.	If Login is successful then click on Logout link
			//For step a, b & c use absolute xpath for step d use link text / partial link text

		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://practicetestautomation.com/practice-test-login/"); 
		     driver.findElement(By.xpath("/html/body/div/div/section/section/div/div[1]/input")).sendKeys("student");
		     driver.findElement(By.xpath("/html/body/div/div/section/section/div/div[2]/input")).sendKeys("Password123");
		     driver.findElement(By.xpath("/html/body/div/div/section/section/div/button")).click();		
		     
		     
		     driver.findElement(By.partialLinkText("Log out")).click();		
		     
		     
		     
	}

}
