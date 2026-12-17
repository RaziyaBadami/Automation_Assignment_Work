package com.Assignments;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Synchonization_FluentWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
      WebDriver driver = new FirefoxDriver();
		      
	   driver.manage().window().maximize();
		
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login/");
	
	FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver);
	
	wait.withTimeout(Duration.ofSeconds(5))
	.ignoring(NoSuchElementException.class)
	.pollingEvery(Duration.ofMillis(1))
	.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("admin");
	}
/*
 * Please wait maximum of 5 seconds till the control is not visible.
 * After very milliseconds check whether the control is loaded or not(condition is atisfied or not)
 * meanwhile if any other exception than NoSuchElement is thrown then terminate the execution
 *and throw that exception
 */
}
