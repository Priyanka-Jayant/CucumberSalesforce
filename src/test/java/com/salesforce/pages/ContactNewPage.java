package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.salesforce.base.BasePage;

public class ContactNewPage extends BasePage{

	
	   public ContactNewPage(WebDriver driver) {
		super(driver);
	   
       addObject("contactLastName", By.id("name_lastcon2"));
       addObject("accountName",By.id("con4"));
       addObject("contactsavebtn",By.xpath("//input[@value=' Save ']"));
       addObject("verifycontactheader", By.xpath("//h2[@class='pageDescription']"));
       addObject("contactsavendnewbtn", By.xpath("//input[@value='Save & New']"));
    
      
}
}