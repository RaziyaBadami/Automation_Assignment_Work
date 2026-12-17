package com.WebDriverDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDownList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
    WebDriver driver = new FirefoxDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/?m=1");

	WebElement drList=driver.findElement(By.id("country"));
	
	Select Countrydrp=new Select(drList);
	//Select class object accept object of webelement as a parameter
	//Now onwards every operation on dropdown list is supposed to be performed only 
	//via this object (Countrydrp)
	
	System.out.println("Selected country:  "+Countrydrp.getFirstSelectedOption().getText());
	
	List<WebElement> allCountries=Countrydrp.getOptions();
	System.out.println("Total countries:   "+allCountries.size());
	System.out.println(allCountries.get(2).getText());;
	
	for(int i=0;i<allCountries.size();i++)
	{
		System.out.println(allCountries.get(i).getText());
	}
	
	System.out.println("----------------------");
	
	for(WebElement c:allCountries)
	{
		System.out.println(c.getText());
	}
	
	//Countrydrp.selectByVisibleText("France");
	//Countrydrp.selectByContainsVisibleText("alia");//selects Australia
	//Countrydrp.selectByValue("Brazil");
	Countrydrp.selectByIndex(9);//zero based integer index
	System.out.println("selected country is:  "+Countrydrp.getFirstSelectedOption().getText());
	
	}

}
