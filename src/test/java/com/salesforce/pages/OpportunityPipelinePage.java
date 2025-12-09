package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class OpportunityPipelinePage extends BasePage{

	public OpportunityPipelinePage(WebDriver driver) {
		super(driver);
		addObject("optypipelinepageheader", By.xpath("//h1[text()='Opportunity Pipeline']"));
		
	}

}
