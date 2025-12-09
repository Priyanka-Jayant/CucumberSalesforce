package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class OptyQuerterReportPage extends BasePage{

	public OptyQuerterReportPage(WebDriver driver) {
		super(driver);
		addObject("headeroptyreportname", By.xpath("//h1[text()='Opportunity Report']"));
	}

}
