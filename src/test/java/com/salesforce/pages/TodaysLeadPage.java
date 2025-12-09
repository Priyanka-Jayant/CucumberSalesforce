package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class TodaysLeadPage extends BasePage {

	public TodaysLeadPage(WebDriver driver) {
		super(driver);
		addObject("verifytodaysleadpage", By.xpath("//select[contains(@id,'listSelect')]"));
	
	}


}
