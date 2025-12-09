package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class OptyStuckReportPage extends BasePage{

	public OptyStuckReportPage(WebDriver driver) {
		super(driver);
		addObject("optystuckpageheader", By.xpath("//h1[text()='Stuck Opportunities']"));
	
		
	}

}
