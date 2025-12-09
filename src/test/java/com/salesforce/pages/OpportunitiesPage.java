package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class OpportunitiesPage extends BasePage{

	public OpportunitiesPage(WebDriver driver) {
		super(driver);
		
		addObject("drpdwnOpty",By.id("fcf"));
		addObject("createnewaccopty", By.xpath("//input[@name='new']"));
		addObject("optypipelinelink", By.xpath("//a[contains(text(),'Opportunity Pipeline')]"));
		addObject("optystucklink", By.xpath("//a[contains(text(),'Stuck Opportunities')]"));		
		addObject("drpdwninterval", By.xpath("//select[@id='quarter_q']"));
		addObject("drpdwninclude", By.xpath("//select[@id='open']"));
		addObject("runreport", By.xpath("//input[@value='Run Report']"));
	}

}
