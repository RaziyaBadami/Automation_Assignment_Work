package com.WebDriverDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D01LaunchingChrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
       
      driver.get("https://www.google.com");//always pass the url in absolute format like it
      //(should always starts with // ) absolute url starts with http
      
      driver.manage().window().maximize();
      
      driver.close();//if u get socket exception neglect it
      //driver.close method will close the browser window opened by current webdriver object
      //two browser modes are restore and maximise mode
      
		
	}

}
