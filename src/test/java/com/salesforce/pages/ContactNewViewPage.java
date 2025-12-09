package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class ContactNewViewPage extends BasePage{

	public ContactNewViewPage(WebDriver driver) {
		super(driver);
		
     	addObject("viewName", By.xpath("//input[contains(@name,'fname')]"));
		addObject("uniqueViewName", By.id("devname"));
		addObject("saveButton", By.xpath("//input[contains(@value,' Save ')]"));
		addObject("verifycontactnewviewname", By.xpath("//select[contains(@id,'listSelect')]"));
		addObject("errormsg", By.xpath("//div[@class='errorMsg']"));
		addObject("cancelbtn", By.xpath("//input[@value='Cancel']"));
		addObject("verifycontacthome", By.xpath("//h2[contains(text(),'Home')]"));
			
	}

}
