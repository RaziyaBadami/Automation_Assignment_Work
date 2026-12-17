package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.time.Duration;


//import com.google.protobuf.Duration;




public class implicit_wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
       WebDriver driver = new FirefoxDriver();
		      
	   driver.manage().window().maximize();
	   try {
		// Set Implicit Wait for 10 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Navigate to Saucedemo
		driver.get("https://www.saucedemo.com/");
		// Find the username field
		WebElement usernameField = driver.findElement(By.id("user-name"));
		// Enter username
		usernameField.sendKeys("standard_user");
		System.out.println("Username entered successfully.");
		}
		finally {
		// Close browser
		driver.quit();

	}

	}
}