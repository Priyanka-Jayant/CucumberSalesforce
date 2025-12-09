package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.salesforce.base.BasePage;

public class MergeAccountPage extends BasePage{

	public MergeAccountPage(WebDriver driver) {
		super(driver);
		
		    addObject("FindAccTextbox", By.id("srch"));
	        addObject("FindAccBtn", By.xpath("//input[contains(@value,'Find Accounts')]"));
	        addObject("Checkbox1", By.id("cid0"));
	        addObject("Checkbox2", By.id("cid1"));
	        addObject("Checkbox3", By.id("cid2"));
	        addObject("NextMergeBtn", By.xpath("//input[contains(@name,'goNext')]"));
	        addObject("MergeBtn", By.xpath("//input[@value=' Merge ']"));
	        addObject("verifymergeacc", By.xpath("//tr[contains(@class,'dataRow')][1]//th/a"));
	}

}
