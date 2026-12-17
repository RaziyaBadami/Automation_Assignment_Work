package com.Assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Relative_Xpath12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//12.	Open https://practicetestautomation.com/practice-test-login/
			//a.	Enter user name as student
			//b.	Enter password as Password123
			//c.	Click on Login button
			//d.	If Login is successful then click on Logout link
			//For step a, b & c use Relative xpath for step d use link text / partial link text

		

		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		
		     
		     
		     
		
	}

}
