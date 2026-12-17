package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import com.google.protobuf.Duration;
import java.util.concurrent.TimeUnit;

public class Login_Logout_CssSelector_07 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		

//7.	Open https://www.saucedemo.com/
//a.	Enter user name as standard_user
//b.	Enter password as secret_sauce
//c.	Click on Login button
//d.	Check whether the login is successful or not and display the message as test case pass or fail
//Use CssSelector single attribute as well as multiple attributes

		
		
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		  WebDriver driver = new FirefoxDriver();
		  Thread.sleep(5);
		  driver.manage().window().maximize();
		      //URL launch
		     try {
		     
		driver.get("https://www.saucedemo.com/"); 
		//input[type='text'][name='username']
		driver.findElement(By.cssSelector("input[id='user-name'][class='input_error form_input']")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("input#login-button")).click();
		
		String currentUrl=driver.getCurrentUrl();
		if(currentUrl.contains("inventory"))
		
         {
		 System.out.println("current Url is: "+currentUrl);
		 System.out.println("Test Case Pass: Login was successful.");
         } else 
         {
             System.out.println("Test Case Fail: Login unsuccessful.");
         }

     }
		  catch (Exception e)
	   {
      // If elements are not found (e.g., login failed and stayed on login page), catch exception
         System.out.println("Test Case Fail: Login unsuccessful or element not found. Error: " + e.getMessage());
          } 
		     finally
		     {
         // 7. Close the browser
            driver.quit();
       }	
		     }

}



