package com.WebDriverDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Table_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Ctrl+Shift+O to import all in the class
		/*
		 * Possible operations on static table.
		 * 1.Read Title of each column
		 * 2.Get total no of rows
		 * 3.Get any specific row
		 * 4.Display all rows
		 * 5.Display single column
		 * 6.Get the value of specific cell
		 */
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
     WebDriver driver = new FirefoxDriver();
		      
	   driver.manage().window().maximize();
		
	driver.get("https://testautomationpractice.blogspot.com/?m=");
		//List<WebElement> headers=driver.findElements(By.tagName("th"));
	List<WebElement> headers=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th"));
		
		for(WebElement h:headers)
		{
		System.out.println(h.getText());	
			
		List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
	    
		System.out.println("Total Rows: "+rows.size());
		
		System.out.println(rows.get(5).getText());
		
		//Data of a single column
		
		List <WebElement> bookName=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/td(1)"));
		System.out.println("Data From Book Name");
		for(WebElement bn:bookName)
			
		{
			System.out.println("rows.get(5).getText()");
		}
			
			
			
		driver.close();
	}

}
}
