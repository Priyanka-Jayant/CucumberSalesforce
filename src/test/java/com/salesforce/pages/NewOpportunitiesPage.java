package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class NewOpportunitiesPage extends BasePage{

	public NewOpportunitiesPage(WebDriver driver) {
		super(driver);
		addObject("optyname", By.id("opp3"));
		addObject("optyaccname", By.id("opp4"));
		//addObject("accwindowicon", By.id("opp4_lkwgt"));
		//addObject("newwindowframe", By.id("resultsFrame"));
		//addObject("optyaccwindowtable", By.xpath("//div[@class='pbBody']//table[@class='list']"));
		addObject("createdate", By.id("opp9"));
		//addObject("selectdate", By.id("datePicker"));
		//addObject("selectmonth", By.id("calMonthPicker"));
		//addObject("selectyear", By.id("calYearPicker"));
		//addObject("pickdate", By.xpath("//table[@id='datePickerCalendar']//td[text()='11']"));
		addObject("drpdwnstage", By.id("opp11"));
		addObject("optypobability", By.id("opp12"));
		addObject("drpdwnleadsrce", By.id("opp6"));
		//addObject("searchname", By.id("lksrch"));
		//WebElement searchname = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("lksrch")));
		addObject("primarycmpgnsrc", By.id("opp17"));
		//addObject("noRecordMsg", By.xpath("//td[contains(text(),'No records found due to one of the following:')]"));
		addObject("optysave", By.xpath("//input[@value=' Save ']"));
		addObject("verifyheader", By.className("pageDescription"));
	}

}
