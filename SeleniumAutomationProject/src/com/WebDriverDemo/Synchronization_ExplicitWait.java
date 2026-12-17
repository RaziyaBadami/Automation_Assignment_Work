package com.WebDriverDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import dev.failsafe.internal.util.Durations;

public class Synchronization_ExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
       WebDriver driver = new ChromeDriver();
       
       driver.manage().window().maximize();
       
       driver.get("http://omayo.blogspot.com/");
      // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));//it will not wait for complete 20 seconds .
     
       
       driver.findElement(By.xpath("//button[@onclick='setTimeout(myFunctionAXD,10000)']")).click();
       
       WebElement checkbox=driver.findElement(By.id("dte"));
     
       
       System.out.println("Before:-----");
       System.out.println("Enabled: "  +checkbox.isEnabled());
       System.out.println("Selected: "  +checkbox.isSelected());
       
      // wait.until(ExpectedConditions.elementToBeClickable(checkbox));
     //  checkbox.click();
       
       
       wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
       
       System.out.println("After------");
       System.out.println("Enabled:  " +checkbox.isEnabled() );
       System.out.println("Selected:  " +checkbox.isSelected());
       
	
       
	
	}
	
	

}
