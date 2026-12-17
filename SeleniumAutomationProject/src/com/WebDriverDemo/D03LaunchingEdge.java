package com.WebDriverDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D03LaunchingEdge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
		WebDriver driver=new EdgeDriver();
		
		driver.manage().window().maximize();
			
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		String url=driver.getCurrentUrl();
		
		System.out.println("URL: "+url);
		
		//driver.manage().window().maximize();
		
		//driver.close();
		
		
		
	}

}
