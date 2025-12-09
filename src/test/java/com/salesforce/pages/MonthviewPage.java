package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class MonthviewPage extends BasePage{

	public MonthviewPage(WebDriver driver) {
		super(driver);
		
		 addObject("verifyHeaderName", By.xpath("//h1[contains(text(),'Calendar for Priyanka')]"));
		 addObject("calendarEvent", By.xpath("//td[contains(@class,'calToday')]//a[contains(text(),'Other')]"));
	}

}
