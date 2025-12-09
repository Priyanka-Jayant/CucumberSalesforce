package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.salesforce.base.BasePage;

public class ContactPage extends BasePage{

	public ContactPage(WebDriver driver) {
		super(driver);
		
		addObject("contactNewButton",By.xpath("//input[@value=' New ']"));
		addObject("createNewViewLink", By.xpath("//a[contains(text(),'Create New View')]"));
		addObject("drpdwnrecentlycreate", By.id("hotlist_mode"));
		addObject("verifyrecentcreateacc", By.xpath("//tr[contains(@class,'dataRow')][1]//th/a"));
		addObject("drpdwncontact", By.id("fcf"));
		addObject("gobtn", By.xpath("//input[@value=' Go! ']"));
		addObject("verifymycontact", By.xpath("//select[contains(@id,'listSelect')]"));
		addObject("selectfirstrowlink", By.xpath("//div[@class='hotListElement']//tbody/tr[2]//th/a"));
		addObject("verifycontactheader", By.xpath("//h2[@class='pageDescription']"));
	}

}
