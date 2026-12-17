package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//11.	Open https://register.rediff.com/register/register.php?FormName=user_details
			//a.	Enter full Name
			//b.	Enter rediff id
			//c.	Enter password
			//d.	Enter retype password
			//Use Absolute XPath
		
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		      //URL launch
		     driver.get("https://register.rediff.com/register/register.php?FormName=user_details"); 
		     driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("Raziya_Badami");
		     
		     //driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("Raziya");
		   
		     
		     //*[@id="logineeda9df5"]
		    // driver.findElement(By.xpath("//*[@id=//logineeda9df5//]")).sendKeys("Raziya");
		     driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).click();
		     
		     driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[6]/div/input")).sendKeys("Shahrukhkhan");
		     driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[7]/div/input")).sendKeys("Shahrukhkhan");
		     //driver.findElement(By.xpath("")).click();	
		     
		   
		     //driver.findElement(By.partialLinkText("Log out")).click();		
		     
		
		
	}

}
