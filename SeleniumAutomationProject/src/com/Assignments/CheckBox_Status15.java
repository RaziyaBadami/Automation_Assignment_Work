package com.Assignments;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;




//15.	Open https://echoecho.com/htmlforms09.htm
//a.	Display the status of all 3 check boxes (Visible, Enable, Selected)
//b.	Select only unselected checkboxes
//c.	Display the status 

public class CheckBox_Status15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
		
		      WebDriver driver = new ChromeDriver();
		     driver.manage().window().maximize();
		
		     driver.get("https://echoecho.com/htmlforms09.htm"); 
		     
		   
	      WebElement checkbox1=driver.findElement(By.xpath("//input[@name='Checkbox'][1]"));
	      WebElement checkbox2=driver.findElement(By.xpath("//input[@name='Checkbox'][2]"));
	      WebElement checkbox3=driver.findElement(By.xpath("//input[@name='Checkbox'][3]"));
	      
	      System.out.println("--------------Before-----------------------------------");
          System.out.println("-------------------------------------------------");
	   //  boolean isChecked = checkbox.isSelected();
	       System.out.println("Is checkbox1 selected? " + checkbox1.isSelected());
	       System.out.println("Is checkbox1 visible? " + checkbox1.isDisplayed());
	       System.out.println("Is checkbox1 Enabled? " + checkbox1.isEnabled());
	       //System.out.println("Is checkbox checked? " + checkbox1.isSelected());
	      
	       System.out.println("-------------------------------------------------");
	       
	       
	       System.out.println("Is checkbox2 Selected? " + checkbox2.isSelected());
	       System.out.println("Is checkbox2 Visible? " + checkbox2.isDisplayed());
	       System.out.println("Is checkbox2 Enabled? " + checkbox2.isEnabled());
	       System.out.println("-------------------------------------------------");
	       
	       System.out.println("Is checkbox3 Selected? " + checkbox3.isSelected());
	       System.out.println("Is checkbox3 visible? " + checkbox3.isDisplayed());
	       System.out.println("Is checkbox3 Enabled? " + checkbox3.isEnabled());

	   
	       System.out.println("-------------------------------------------------");
	       System.out.println("-------------------------------------------------");
	       
	       // Check if checkbooks is already selected
           if (!checkbox1.isSelected()) {
        	   checkbox1.click(); // Select it
               System.out.println("Checkbox was not selected. Now selected.");
           } else {
               System.out.println("Checkbox is already selected.");
           }
	       
           
           System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
           
           if (!checkbox2.isSelected()) {
        	   checkbox2.click(); // Select it
               System.out.println("Checkbox was not selected. Now selected.");
           } else {
               System.out.println("Checkbox is already selected.");
           }
           
           System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
           
           if (!checkbox3.isSelected()) {
        	   checkbox3.click(); // Select it
               System.out.println("Checkbox was not selected. Now selected.");
           } else {
               System.out.println("Checkbox is already selected.");
           }
           
           System.out.println("------------------After Clicking---------------------------");
           System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
           
           System.out.println("Is checkbox1 selected? " + checkbox1.isSelected());
	       System.out.println("Is checkbox1 visible? " + checkbox1.isDisplayed());
	       System.out.println("Is checkbox1 Enabled? " + checkbox1.isEnabled());
	       //System.out.println("Is checkbox checked? " + checkbox1.isSelected());
	      
	       System.out.println("-------------------------------------------------");
	       System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
	       
	       System.out.println("Is checkbox2 Selected? " + checkbox2.isSelected());
	       System.out.println("Is checkbox2 Visible? " + checkbox2.isDisplayed());
	       System.out.println("Is checkbox2 Enabled? " + checkbox2.isEnabled());
	       System.out.println("-------------------------------------------------");
	       System.out.println("-------------------------------------------------");
           System.out.println("-------------------------------------------------");
	       
	       System.out.println("Is checkbox3 Selected? " + checkbox3.isSelected());
	       System.out.println("Is checkbox3 visible? " + checkbox3.isDisplayed());
	       System.out.println("Is checkbox3 Enabled? " + checkbox3.isEnabled());
	       
	       
	       //Another way to check the status of checkbox
	    //   if(checkbox1.isSelected()==false && checkbox1.isEnabled()==true)
	    	//   checkbox1.click();
	     	       
	       }
	       }
	

