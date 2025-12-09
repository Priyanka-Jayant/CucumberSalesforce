package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class LeadsNewPage extends BasePage{

	public LeadsNewPage(WebDriver driver) {
		super(driver);
		
		addObject("leadLastName", By.id("name_lastlea2"));
		addObject("leadCompanyName", By.id("lea3"));
		addObject("saveButton", By.xpath("//input[@name='save']"));
		addObject("verifyleadaccname", By.id("lea2_ilecell"));
		
		
	}

}
