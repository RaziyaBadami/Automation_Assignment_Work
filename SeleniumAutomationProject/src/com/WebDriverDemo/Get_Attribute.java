package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Get_Attribute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
    WebDriver driver = new FirefoxDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/?m=1");
	WebElement homelink=driver.findElement(By.linkText("Home"));
	System.out.println("Href Attribute:    " +homelink.getAttribute("href"));
	
	//System.out.println("##################################");
	
	System.out.println("Href Attribute:    " +homelink.getText());
	WebElement textbox=driver.findElement(By.id("name"));
	//System.out.println("##################################");
	
	System.out.println("Class of control:    " +textbox.getAttribute("class"));
	System.out.println("Type of COntrol:     " +textbox.getAttribute("type"));//Attribute names are case sensitive
	System.out.println("Placeholder of Control:    " +textbox.getAttribute("placeholder"));
	
//	driver.close();
	}

}
