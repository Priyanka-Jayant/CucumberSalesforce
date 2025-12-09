package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class MysettingPage extends BasePage{

	public MysettingPage(WebDriver driver) {
		super(driver);
		
		addObject("MysettingPage",By.xpath("//a[contains(text(),'My Settings')]"));
		addObject("Personalink",By.id("PersonalInfo_font"));
		addObject("LoginHistoryLink", By.id("LoginHistory_font"));
		addObject("downloadhistory", By.className("pShowMore"));
        addObject("DisplayLayoutLink", By.id("DisplayAndLayout_font"));
        addObject("CustomizeTabsLink", By.id("CustomizeTabs_font"));
        addObject("AppDropdown", By.id("p4"));
        addObject("TabDropdown", By.id("duel_select_0"));
        addObject("ArrowBtn", By.xpath("//img[@class='rightArrowIcon']"));
        addObject("SaveBtn", By.xpath("//input[@title='Save']"));
        addObject("EmailSetupLink", By.id("EmailSetup_font"));
        addObject("EmailSettingsLink", By.id("EmailSettings_font"));
        addObject("SenderName", By.id("sender_name"));
        addObject("SenderEmail", By.id("sender_email"));
        addObject("AutoBcc", By.id("auto_bcc1"));
        addObject("EmailSaveBtn", By.xpath("//input[@name='save']"));
        addObject("CalendarLink", By.id("CalendarAndReminders_font"));
        addObject("RemindersLink", By.id("Reminders_font"));
        addObject("TestReminderBtn", By.id("testbtn"));
		
	}
	
	public void clickpersonallink() {
		clickbutton("Personalink");
	}
	public void clickloginhistory() {
		clickbutton("LoginHistoryLink");
		clickbutton("downloadhistory");
		
	}
	
	public void clickDisplayLayoutLink(String value) {
		clickbutton("DisplayLayoutLink");
		clickbutton("CustomizeTabsLink");
		selectByvalue("AppDropdown",value);
	}
	
	public void selecttab(String value) {
		selectByvalue("TabDropdown",value);
		clickbutton("ArrowBtn");
		clickbutton("SaveBtn");
		
	}
	
	public void clickemaillink() {
		clickbutton("EmailSetupLink");	
	}
	
	public void clickemailsettinglink(String senderName,String senderEmail) {
		clickbutton("EmailSettingsLink");
		enterintotextbox("SenderName",senderName);
		enterintotextbox("SenderEmail",senderEmail);
		clickbutton("AutoBcc");
		clickbutton("EmailSaveBtn");
	}
	
	public void clickcalenderreminder() {
		clickbutton("CalendarLink");
		clickbutton("RemindersLink");
		clickbutton("TestReminderBtn");
	}

}
