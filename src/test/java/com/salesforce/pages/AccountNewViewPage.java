package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class AccountNewViewPage extends BasePage{

	public AccountNewViewPage(WebDriver driver) {
		super(driver);
		//addObject("createnewview",By.xpath("//a[contains(text(),'Create New View')]"));
		addObject("viewname",By.xpath("//input[contains(@name,'fname')]"));
		addObject("viewuniqname",By.id("devname"));
		addObject("savebtn",By.xpath("//input[contains(@value,' Save ')]"));
		addObject("verifyfname",By.xpath("//select[contains(@id,'listSelect')]"));
		
	}

}
