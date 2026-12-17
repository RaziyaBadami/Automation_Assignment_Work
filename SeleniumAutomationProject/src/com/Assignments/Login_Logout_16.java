package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

//import com.google.protobuf.Duration;

public class Login_Logout_16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//16.	Open https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
			//a.	Enter user name as admin
			//b.	Enter password as admin123
			//c.	Click on Login button
			//d.	(For Logout) Click on Arrow after user name
			//e.	Click on Logout link

		//Explicit wait example
		
		System.setProperty("webdriver.gecko.driver",
		         "C://Users//lenovo//Downloads//geckodriver.exe");
		
        WebDriver driver = new ChromeDriver();
        

		 try {
	            // Maximize window and open the OrangeHRM demo URL
	            driver.manage().window().maximize();
	            driver.get("https://opensource-demo.orangehrmlive.com/");

	            // Set up an Explicit Wait (up to 10 seconds) for dynamic elements to load
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	            // 1. Locate and enter Username
	            WebElement usernameField = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
	            );
	            usernameField.sendKeys("Admin");

	            // 2. Locate and enter Password
	            WebElement passwordField = driver.findElement(By.name("password"));
	            passwordField.sendKeys("admin123");

	            // 3. Click the Login button
	            WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
	            loginButton.click();

	            // 4. Verify successful login by waiting for the Dashboard header
	            WebElement dashboardHeader = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']"))
	            );
	            
	            if (dashboardHeader.isDisplayed()) {
	                System.out.println("Login Successful!");
	            }

	            // 6. Open the User Profile Dropdown in the top-right corner
	            WebElement userDropdown = wait.until(
	                ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-tab"))
	            );
	            userDropdown.click();

	            // 7. Click Logout
	            WebElement logoutLink = wait.until(
	                ExpectedConditions.elementToBeClickable(By.linkText("Logout"))
	            );
	            logoutLink.click();

	            // Verify logout by waiting for the login button to reappear
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit']")));
	            System.out.println("Successfully logged in and logged out!");

	            
	        } catch (Exception e) {
	            System.out.println("Login Failed: " + e.getMessage());
	        } finally {
	            // Close the browser
	            //driver.quit();
	        }
	}

}
