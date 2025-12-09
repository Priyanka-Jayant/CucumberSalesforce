package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class CustomizationTabPage extends BasePage{

	public CustomizationTabPage(WebDriver driver) {
		super(driver);
		
		addObject("selectedTabs", By.id("duel_select_1"));
		addObject("availableTabs", By.id("duel_select_0"));
		addObject("downArrowBtn", By.xpath("//img[@alt='Remove']"));
		addObject("addArrowBtn", By.xpath("//img[@alt='Add']"));
		addObject("saveBtn", By.xpath("//input[@value=' Save ']"));
		addObject("verifyRemoveTab", By.xpath("//a[@title='Reports']"));
	}

}
