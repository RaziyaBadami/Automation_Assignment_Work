package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Thread_Sleep {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		
		driver.get("https://example.com");

		driver.findElement(By.id("loadButton")).click();

		// Hard wait for 3 seconds
		Thread.sleep(3000);

		driver.findElement(By.id("nextStep")).click();
		driver.quit();
		
		
	}

}
