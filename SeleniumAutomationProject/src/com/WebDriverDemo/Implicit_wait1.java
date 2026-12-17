package com.WebDriverDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicit_wait1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
       WebDriver driver = new ChromeDriver();
       
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//Implicit wait globally declared
       
       driver.get("http://omayo.blogspot.com/");
       
       driver.findElement(By.xpath("//button[@onclick='setTimeout(myFunctionAXD,10000)']")).click();
       
       WebElement checkbox=driver.findElement(By.id("dte"));
       
       System.out.println("Before:-----");
       System.out.println("Enabled: "  +checkbox.isEnabled());
       System.out.println("Selected: "  +checkbox.isSelected());
       
       Thread.sleep(10000);
        checkbox.click();
       
       System.out.println("After------");
       System.out.println("Enabled:  " +checkbox.isEnabled() );
       System.out.println("Selected:  " +checkbox.isSelected());
       
	
       
	
	}

}
