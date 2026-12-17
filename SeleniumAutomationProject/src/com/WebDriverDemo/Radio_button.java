package com.WebDriverDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Radio_button {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
    WebDriver driver = new FirefoxDriver();
	driver.manage().window().maximize();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	
	WebElement radiobutton_f=driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
	 System.out.println("--------------Before-----------------------------------");
     System.out.println("-------------------------------------------------");
  //  boolean isChecked = checkbox.isSelected();
      System.out.println("Is radio button selected? " + radiobutton_f.isSelected());
      System.out.println("Is radio button visible? " + radiobutton_f.isDisplayed());
      System.out.println("Is radio button Enabled? " + radiobutton_f.isEnabled());
      
	
	radiobutton_f.click();
	//WebElement radiobutton_m=driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
	  System.out.println("--------------After-----------------------------------");
      System.out.println("-------------------------------------------------");
   //  boolean isChecked = checkbox.isSelected();
       System.out.println("Is radio button selected? " + radiobutton_f.isSelected());
       System.out.println("Is radio button visible? " + radiobutton_f.isDisplayed());
       System.out.println("Is radio button Enabled? " + radiobutton_f.isEnabled());
       
		
		
		
	}

}
