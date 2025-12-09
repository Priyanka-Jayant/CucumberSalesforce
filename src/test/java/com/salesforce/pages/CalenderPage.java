package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class CalenderPage extends BasePage{

	public CalenderPage(WebDriver driver) {
		super(driver);

		   // addObject("homeTabFullName", By.xpath("//a[contains(@href,'/00U/c?md3')]"));
	       // addObject("usernameHeader", By.xpath("//h1[@class='pageType']"));
	        addObject("selectTime", By.xpath("//tbody[@id='calTableBody']//a[contains(text(),'9:00 PM')]"));
	        addObject("selectTimeForRecurrence", By.xpath("//tbody[@id='calTableBody']//a[contains(text(),'4:00 PM')]"));
	        addObject("subjectField", By.id("evt5"));
	        addObject("subCombo", By.xpath("//img[@alt='Subject Combo (New Window)']"));
	        addObject("comboBox", By.xpath("//a[contains(text(),'Other')]"));
	        addObject("verifysubjecttxtbox", By.id("evt5"));
	        addObject("txtboxTimePicker", By.name("EndDateTime_time"));
	        addObject("dropDownTimePicker", By.id("simpleTimePicker"));	        
	        addObject("timePickerOptions", By.className("simpleHour"));
	        addObject("checkboxRecurrence", By.id("IsRecurrence"));
	        addObject("weeklyRadioBtn", By.id("rectypeftw"));
	        addObject("selectWeekday", By.id("16"));
	        addObject("endDateField", By.xpath("//input[@id='RecurrenceEndDateOnly']"));
	        addObject("saveBtn", By.xpath("//input[@value=' Save ']"));
	        addObject("monthViewBtn", By.xpath("//img[@alt='Month View']"));
	        addObject("verifyHeaderName", By.xpath("//h1[contains(text(),'Calendar for Priyanka')]"));

	        addObject("events", By.xpath("//div[@class='multiLineEventBlock dragContentPointer']"));
	}

}
