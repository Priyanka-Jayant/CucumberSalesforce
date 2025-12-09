package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class AccountReportPage extends BasePage{

	public AccountReportPage(WebDriver driver) {
		super(driver);
        //addObject("Report30Days", By.xpath("//a[contains(text(),'Accounts with last activity > 30 days')]"));
        
        addObject("DateDropdown", By.id("ext-gen20"));
        addObject("CreatedDateOption", By.xpath("//div[@class='x-combo-list-item' and text()='Created Date']"));

        addObject("FromDateIcon", By.id("ext-gen153"));
        addObject("FromDateTodayBtn", By.xpath("//button[text()='Today']"));

        addObject("SaveReportBtn", By.xpath("//button[text()='Save']"));
        addObject("ReportNameInput", By.xpath("//input[@name='reportName']"));
        addObject("UniqueNameInput", By.xpath("//input[@name='reportDevName']"));

        addObject("SaveAndRunBtn", By.id("dlgSaveAndRun"));
        addObject("CloseDialog", By.id("stateCountryPicklistWarningX"));
        addObject("verifyreportheader", By.xpath("//h1[contains(@class,'noSecondHeader')]"));
        
	}

}
