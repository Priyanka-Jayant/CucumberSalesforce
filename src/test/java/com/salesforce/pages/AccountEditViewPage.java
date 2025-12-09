package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class AccountEditViewPage extends BasePage{

	public AccountEditViewPage(WebDriver driver) {
		super(driver);
		//addObject("ViewDropdown", By.id("fcf"));
	   //addObject("EditBtn", By.xpath("//a[contains(text(),'Edit')]"));
	    addObject("EditNewViewName", By.xpath("//input[contains(@name,'fname')]"));
	    addObject("FilterAccountDropdown", By.id("fcol1"));
	    addObject("FilterOperatorDropdown", By.id("fop1"));
	    addObject("FilterValueInput", By.id("fval1"));
	    addObject("SaveBtn", By.xpath("//input[contains(@value,' Save ')]"));
	    addObject("verifyfname",By.xpath("//select[contains(@id,'listSelect')]"));
	}

}
