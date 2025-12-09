package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class CreateAccountPage extends BasePage{

	public CreateAccountPage(WebDriver driver) {
		super(driver);
		
		addObject("createnewacc", By.xpath("//input[@name='new']"));
		addObject("ViewDropdown", By.id("fcf"));
		addObject("EditBtn", By.xpath("//a[contains(text(),'Edit')]"));
		addObject("createnewview",By.xpath("//a[contains(text(),'Create New View')]"));	
		addObject("MergeAccountsLink", By.xpath("//a[contains(text(),'Merge Accounts')]"));
		addObject("Report30Days", By.xpath("//a[contains(text(),'Accounts with last activity > 30 days')]"));
		addObject("accountname", By.id("acc2"));
		addObject("drpdwntype", By.id("acc6"));
		addObject("custpriority", By.id("00NdL00001gKcy7"));
		addObject("savebtn", By.xpath("//input[contains(@value,' Save ')]"));	
		addObject("verifyaccname", By.xpath("//h2[@class='pageDescription']"));
	}
	
	public void clickcreateNewacc(String straccname,String strvalue,String strprority) {
		clickbutton("createnewacc");
		enterintotextbox("accountname",straccname);
		selectByvalue("drpdwntype",strvalue);
		selectByvalue("custpriority",strprority);
		clickbutton("savebtn");
		
	}
	public String verifyacc() {
		waitforwebelement("verifyaccname");
		return getElement("verifyaccname").getText();  
	}

}
