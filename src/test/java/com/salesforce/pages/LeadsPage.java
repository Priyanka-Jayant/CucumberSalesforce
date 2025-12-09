package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.salesforce.base.BasePage;

public class LeadsPage extends BasePage{

	public LeadsPage(WebDriver driver) {
		super(driver);
		addObject("VerifyLeadspage", By.xpath("//h1[text()='Leads']"));
		addObject("drpdwmleads", By.id("fcf"));
		addObject("gobtn", By.xpath("//input[@value=' Go! ']"));
		addObject("leadnew", By.xpath("//input[@value=' New '] "));
		
	}

}
