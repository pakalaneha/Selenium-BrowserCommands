package com.CasestudiesBrowserCommands;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FirefoxTest {
	@Test
	public void FirefoxBrowser() {
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		String BrowserTitle1 =  driver.getTitle();
		System.out.println(BrowserTitle1);
		String BrowserURL1 = driver.getCurrentUrl();
		System.out.println(BrowserURL1);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String BrowserTitle2 =  driver.getTitle();
		System.out.println(BrowserTitle2);
		String BrowserURL2 = driver.getCurrentUrl();
		System.out.println(BrowserURL2);
	
		driver.get("http://testfire.net/");
		driver.manage().window().maximize();
		String BrowserTitle3 =  driver.getTitle();
		System.out.println(BrowserTitle3);
		String BrowserURL3 = driver.getCurrentUrl();
		System.out.println(BrowserURL3);
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String BrowserTitle4 =  driver.getTitle();
		System.out.println(BrowserTitle4);
		String BrowserURL4 = driver.getCurrentUrl();
		System.out.println(BrowserURL4);
		
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		String BrowserTitle5 =  driver.getTitle();
		System.out.println(BrowserTitle5);
		String BrowserURL5 = driver.getCurrentUrl();
		System.out.println(BrowserURL5);
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		String BrowserTitle6 =  driver.getTitle();
		System.out.println(BrowserTitle6);
		String BrowserURL6 = driver.getCurrentUrl();
		System.out.println(BrowserURL6);
		
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		String BrowserTitle7 =  driver.getTitle();
		System.out.println(BrowserTitle7);
		String BrowserURL7 = driver.getCurrentUrl();
		System.out.println(BrowserURL7);
		
		driver.get("https://www.ajio.com/");
		driver.manage().window().maximize();
		String BrowserTitle8 =  driver.getTitle();
		System.out.println(BrowserTitle8);
		String BrowserURL8 = driver.getCurrentUrl();
		System.out.println(BrowserURL8);
		
		driver.quit();
	}
}
