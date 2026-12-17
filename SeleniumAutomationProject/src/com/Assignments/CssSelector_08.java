package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CssSelector_08 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//8.	Open https://www.echotrak.com/Login.aspx?ReturnUrl=%2f
			//a.	Enter admin as user name
			//b.	Enter admin123 as password
			//c.	Click on Login button
			//Use CssSelector locator
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new FirefoxDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f"); 
		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("admin");
		Thread.sleep(10);
		driver.findElement(By.cssSelector("input[class='form-control'][placeholder='Password']" )).sendKeys("admin123");
		Thread.sleep(10);
		driver.findElement(By.cssSelector("input[name='Butsub']")).click();
		
		//Thread.sleep(10);
		
		WebElement errormsg=driver.findElement(By.cssSelector("span[class='error']"));
      String msg=  errormsg.getText();
        System.out.println("error message  " +msg);
		
	}

}
