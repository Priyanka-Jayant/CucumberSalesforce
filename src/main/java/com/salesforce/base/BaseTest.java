package com.salesforce.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.salesforce.utilities.FileReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
 protected static WebDriver driver;
	 
	 protected FileReader filereader=new FileReader();
	
		public WebDriver launchapplication() {
			if(driver==null) {
			String browser=filereader.GetProperty("Browser");//reading file from the properties folder,through com.training.utilities			
			if(browser.equalsIgnoreCase("chrome"))	{
			WebDriverManager.chromedriver().setup();
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--incognito");
			options.addArguments("--start-maximized");
			driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox")){
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			}	
			String url=filereader.GetProperty("url1");
		    driver.get(url);		
		}
			return driver;
		}
		
		public WebDriver launchapplicationwithoutcredentials() {
			if(driver==null) {
			String browser=filereader.GetProperty("Browser");//reading file from the properties folder,through com.training.utilities			
			if(browser.equalsIgnoreCase("chrome"))	{
			WebDriverManager.chromedriver().setup();
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--incognito");
			options.addArguments("--start-maximized");
			driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox")){
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			}	
			String url=filereader.GetProperty("url");
		    driver.get(url);		
		}
			return driver;
		}
		
}
