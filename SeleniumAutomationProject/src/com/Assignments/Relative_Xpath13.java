package com.Assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_Xpath13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//13.	Open https://www.saucedemo.com/
			//a.	Enter user name as standard_user
			//b.	Enter password as secret_sauce
			//c.	Click on Login button
			//d.	Check whether the login is successful or not and display the message as test case pass or fail
			//Use Relative XPath

		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		
		     
		
	}

}
